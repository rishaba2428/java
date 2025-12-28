public class StandardRoom extends BasicsFunctionalities implements StandardRoomInterface {

    public void bookRoom(int nights)
    {
        setTotalCost(nights * 3000);
        System.out.println("Room Booked");
    }

    public void checkout() {
        System.out.println("Checked out successfully");
    }
    public void addbreakfast()
    {
        System.out.println("BreakFast Added");
    }





}
