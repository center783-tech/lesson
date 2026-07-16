package senior.borrowGiveBackSystem.carRentSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import senior.borrowGiveBackSystem.carRentSystem.models.Car;

public class CarRespository {

    

    public List<Car> queryAllCars() throws Exception{
        List<Car> cars = new ArrayList<>();
        
        String sql = "SELECT * FROM cars";

        try (
            Connection connection = new DBConnection().getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();
        ){
             while (resultSet.next()){
                int id = resultSet.getInt("id");
                String plate = resultSet.getString("plate");
                String brand = resultSet.getString("brand");
                boolean available = resultSet.getBoolean("available");
                String borrowUser = resultSet.getString("borrow_user");
                int categoryId = resultSet.getInt("category_id");

                Car car = new Car(id, plate, brand, available, borrowUser, categoryId);
                cars.add(car);

        }
        }catch (Exception e) {
                throw new Exception("=====查詢所有車輛失敗====" + e.getMessage());
            }
            return cars;
        }


       



    }


