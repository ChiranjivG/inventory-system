package model;

public class Product {
    private String pid;
    private String name;
    private int count;
    private int availableCount;

    public Product(String pid,
        String name,
        int count,
        int availableCount) {

            this.availableCount = availableCount;
            this.name = name;
            this.count = count;
            this.pid = pid;

    }

    public String getPid() {
        return pid;
    }
    public void setPid(String pid) {
        this.pid = pid;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }   
    public int getCount() {
        return count;
    }
    public void setCount(int count) {
        this.count = count;
    } 
    public int getAvailableCount() {
        return this.availableCount;
    }
    public void setAvailableCount(int availableCount) {
        this.availableCount = availableCount;
    }
}
