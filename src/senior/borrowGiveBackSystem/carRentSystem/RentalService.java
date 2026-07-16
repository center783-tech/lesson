package senior.borrowGiveBackSystem.carRentSystem;
import java.util.List;
import senior.borrowGiveBackSystem.carRentSystem.models.Car;
import senior.borrowGiveBackSystem.main.IBorrowGiveBack;
public class RentalService implements IBorrowGiveBack{

    CarRespository carRespository;

    public RentalService(){
        this.carRespository = new CarRespository();
    }

    public void getAllCars() throws Exception{
        System.out.println("=======查詢所有車輛 開始=======");
        List<Car> cars = this.carRespository.queryAllCars();
        for(Car car : cars){
            System.out.println(
                car.getId()+" "+
                car.getPlate()+" "+
                car.getBrand()+" "+
                car.getAvailable()+" "+
                car.getBorrowUser()+" "+
                car.getCategoryId()+" "
            );
        }
        System.out.println("=======查詢所有車輛 結束=======");
    }

    @Override
    public String borrow (int number,String borrowUser) throws Exception{
        if(borrowUser.isEmpty() || borrowUser == null){
            throw new Exception("租車人姓名不能為空");
        }
       
        
        return "租車成功: 車輛編號"+ number +"已租給"+ borrowUser;
    }

     @Override
    public String giveBack (int number)throws Exception{


        return "還車成功: 車輛編號"+ number +"已歸還";        
    }
}
