package phoneannotations;

import Jdbc.DbConnection;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
@Component
public class PhoneManagerImpl implements PhoneManagerDao {
    @Override
    public void save(PhoneEntity p) {
        try (Connection con = DbConnection.getConnection()) {

            String sql = "INSERT INTO phone (name, model, brand, cost, cameraMP, dor) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setString(2, p.getModel());
            ps.setString(3, p.getBrand());
            ps.setDouble(4, p.getCost());
            ps.setInt(5, p.getCameraMP());
            ps.setString(6, p.getDor());

            ps.executeUpdate();

            System.out.println("Phone inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void updateByid(PhoneEntity p) {
        try (Connection con = DbConnection.getConnection()) {

            String sql = "UPDATE phone SET name=?, model=?, brand=?, cost=?, cameraMP=?, dor=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setString(2, p.getModel());
            ps.setString(3, p.getBrand());
            ps.setDouble(4, p.getCost());
            ps.setInt(5, p.getCameraMP());
            ps.setString(6, p.getDor());
            ps.setInt(7, p.getId());

            ps.executeUpdate();

            System.out.println("Phone updated successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteByid(int id) {
        try (Connection con = DbConnection.getConnection()) {

            String sql = "DELETE FROM phone WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Phone deleted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public PhoneEntity findById(int id) {


        try (Connection con = DbConnection.getConnection()) {
            String sql = "SELECT * FROM phone WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                 return mapToPhone(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

return null;
    }

    private PhoneEntity mapToPhone(ResultSet rs) throws Exception {
        PhoneEntity phone = new PhoneEntity();

        phone.setId(rs.getInt("id"));
        phone.setName(rs.getString("name"));
        phone.setModel(rs.getString("model"));
        phone.setBrand(rs.getString("brand"));
        phone.setCost(rs.getDouble("cost"));
        phone.setCameraMP(rs.getInt("cameraMP"));
        phone.setDor(rs.getString("dor"));

        return phone;
    }

    @Override
    public List<PhoneEntity> findAll() {
        List<PhoneEntity> phones= new ArrayList<>();
        try(Connection con=DbConnection.getConnection())
        {
PreparedStatement ps=con.prepareStatement("select * from phone");
ResultSet rs=ps.executeQuery();
while(rs.next())
{
    PhoneEntity p=mapToPhone(rs);
    phones.add(p);
}
return phones;
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void sortDor() {
        try(Connection con=DbConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement("SELECT * FROM phone \n" +
                    "ORDER BY dor DESC");
            ResultSet rs=ps.executeQuery();
            while(rs.next())
            {
                PhoneEntity p=mapToPhone(rs);
                System.out.println(p);
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

    }

    @Override
    public boolean exists(int id) {
        try(Connection con=DbConnection.getConnection())
        {
            PreparedStatement ps=con.prepareStatement("select * from phone where id=?");
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            if(rs.next())
                return true;
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return false;
    }
}
