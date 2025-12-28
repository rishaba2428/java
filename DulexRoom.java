public class DulexRoom extends BasicsFunctionalities implements DulexRoomInterface
{
    public void bookRoom(int nights)
    {
        setTotalCost(nights * 3000);
        System.out.println("Room Booked");
    }

    public void checkout() {
        System.out.println("Checked out successfully");
    }
    public void addspaAccess()
    {
        System.out.println("Spa Access Added");
    }


}
