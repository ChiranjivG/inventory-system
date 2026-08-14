# Inventory System

Product inventory with order placement and automatic expiry of unconfirmed orders — the reservation
problem behind any checkout flow.

Plain Java, no dependencies. Java 17 or later.

## Running it

```bash
javac -d bin $(find src -name '*.java')
java -cp bin Main
```

The demo adds a product, places orders against it, prints the inventory after each, then sleeps ten
seconds so you can watch reserved-but-unconfirmed stock return to the pool.

## The problem it solves

When a customer places an order, the stock has to be held for them — otherwise two customers can buy
the last item. But if held stock is never released, an abandoned checkout removes that item from sale
forever.

`ProductService.startBackgroundExpiryThread()` starts a daemon sweeper that calls
`ProductRepository.removeExpired()` once a second. Reservations older than five seconds are marked
`CANCELLED` and their stock is credited back.

## Design

```
Main
 ├── ProductService ──── ProductRepository   (products + blockedProducts)
 │      └── daemon sweeper, 1s tick
 └── OrderService ─────── OrderRepository
```

- **A product carries two counts.** `count` is total stock, `availableCount` is what is still
  sellable. Reserving decrements `availableCount` only, so held stock is invisible to new buyers
  without being destroyed.
- **Reservations live in `blockedProducts`**, a `Map<productId, Map<orderId, Order>>`. Holding them
  per product means expiry only has to scan orders for products that actually have holds.
- **`updateInventoryAfterOrder` is the single switch on order status** that moves stock, so the
  reserve/confirm/cancel arithmetic lives in exactly one place.
- **`OrderStatus` is an enum**, so the sweeper's "which orders are stale" test cannot silently
  mismatch a string.

## Layout

```
src/
├── Main.java              runnable demo
├── model/                 Product, Orders, Supplier, User
│   └── enums/             OrderStatus
├── repository/            ProductRepository, OrderRepository
└── service/               ProductService, OrderService
```

## Status

Compiles clean on Java 17+. No automated tests yet.

Known rough edges, kept visible rather than papered over:

- `removeExpired()` removes entries from the inner map while iterating its `entrySet()`, which can
  throw `ConcurrentModificationException`. It needs an `Iterator` with `it.remove()`.
- The sweeper only expires orders in `BLOCKED` state, but `Main` creates orders as `CREATED`, so the
  demo's expiry path does not currently fire. The two need to agree on the initial status.
- `repository/ProductInventory.java` is an empty leftover class and should be deleted.
- The sweeper is a bare `Thread`; a `ScheduledExecutorService` with real shutdown handling would be
  the production choice.
