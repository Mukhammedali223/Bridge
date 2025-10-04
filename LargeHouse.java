public class LargeHouse extends House {
    private final boolean garage;

    public LargeHouse(HouseRenderer renderer,int rooms,boolean garage) {
        super(renderer,rooms);
        this.garage =garage;
    }

    @Override
    public void build() {
        renderer.renderFoundation(rooms);
        renderer.renderWalls("reinforced");
        renderer.renderRoof("spacious");
        if (garage) System.out.println("Including garage");
    }
}