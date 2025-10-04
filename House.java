public abstract class House {
    protected final HouseRenderer renderer;
    protected final int rooms;

    public House(HouseRenderer renderer,int rooms) {
        if (renderer==null) throw new IllegalArgumentException("renderer required");
        if (rooms <=0) throw new IllegalArgumentException("rooms must be >0");
        this.renderer =renderer;
        this.rooms =rooms;
    }
    public abstract void build();
}