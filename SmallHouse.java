public class SmallHouse extends House {
    public SmallHouse(HouseRenderer renderer,int rooms) {
        super(renderer,rooms);
    }
    @Override
    public void build() {
        renderer.renderFoundation(rooms);
        renderer.renderWalls("simple");
        renderer.renderRoof("compact");
    }
}