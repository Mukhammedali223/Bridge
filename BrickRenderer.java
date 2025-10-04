public class BrickRenderer implements HouseRenderer {
    @Override
    public void renderFoundation(int rooms) {
        System.out.println("Concrete foundation for " + rooms + " rooms");
    }


    @Override
    public void renderWalls(String style) {
        System.out.println("Brick walls: " + style);
    }


    @Override
    public void renderRoof(String style) {
        System.out.println("Tile roof: " + style);
    }
}