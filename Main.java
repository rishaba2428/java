public class Main
{
    public static void main(String[]args)
    {
        GuestInterface guest1=new Guest();
        GuestInterface guest2=new Guest();
        DulexRoomInterface dulex =new DulexRoom();
        StandardRoomInterface standard=new StandardRoom();

        guest1.setRoomType("dulex");
        guest1.setNights(2);


         if(guest1.getRoomType()=="dulex")

        {
        dulex.setRoomId(30);
      dulex.bookRoom(guest1.getNights());
       int totalcost=dulex.getTotalCost();
      System.out.println(totalcost);
      dulex.addspaAccess();
      dulex.checkout();
        }

    System.out.println("--------------------------");

        guest2.setRoomType("standard");
        guest2.setNights(4);
        if(guest2.getRoomType()=="standard")

        {
            standard.setRoomId(301);
            standard.bookRoom(guest2.getNights());
            int totalcost = standard.getTotalCost();
            System.out.println(totalcost);
            standard. addbreakfast();
            standard.checkout();
        }

    }
}