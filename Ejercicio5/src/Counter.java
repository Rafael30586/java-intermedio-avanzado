public class Counter {
    private int count;

    public Counter() {
        this.count = 0;
    }

    public synchronized void aumentar(){
        count++;
    }

    public int getCount(){
        return count;
    }
}
