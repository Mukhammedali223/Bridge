public class Main {
        public static void main(String[] args) {
                HouseRenderer wooden =new WoodenRenderer();
                HouseRenderer brick =new BrickRenderer();

                House smallWooden =new SmallHouse(wooden,2);
                House largeBrick =new LargeHouse(brick,5,true);

                smallWooden.build();
                largeBrick.build();
        }
}