public class WoodenRenderer implements HouseRenderer {
    @Override
    public void renderFoundation(int rooms) {
        System.out.println("Wooden foundation for " + rooms + " rooms");
    }


    @Override
    public void renderWalls(String style) {
        System.out.println("Timber walls: " + style);
    }


    @Override
    public void renderRoof(String style) {
        System.out.println("Shingle roof: " + style);
    }
}