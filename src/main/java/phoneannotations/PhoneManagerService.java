package phoneannotations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class PhoneManagerService implements PhoneManagerDao{

    private PhoneManagerDao phoneManagerImpl;
   @Autowired
    PhoneManagerService(PhoneManagerDao phoneManager)
    {
        this.phoneManagerImpl=phoneManager;
    }

    @Override
    public void save(PhoneEntity p) {
        if (p == null ||
                p.getName() == null || p.getName().isBlank() ||
                p.getBrand() == null || p.getBrand().isBlank() ||
                p.getModel() == null || p.getModel().isBlank() ||
                p.getDor() == null || p.getDor().isBlank() ||
                p.getCost() <= 0 ||
                p.getCameraMP() <= 0){
            System.out.println("invalid input");
            return ;}
        else
            phoneManagerImpl.save(p);
    }

    @Override
    public void updateByid(PhoneEntity p) {
        if(phoneManagerImpl.exists(p.getId()))
        {
            phoneManagerImpl.updateByid(p);
        }
        else {
            System.out.println("invalid id");
            return;
        }
    }

    @Override
    public void deleteByid(int id) {
        if(phoneManagerImpl.exists(id))
        {
            phoneManagerImpl.deleteByid(id);
        }
        else{
            System.out.println("invalid id");
            return;
        }

    }

    @Override
    public PhoneEntity findById(int id) {
        if(phoneManagerImpl.exists(id))
        {
            return phoneManagerImpl.findById(id);
        }
        return null;
    }

    @Override
    public List<PhoneEntity> findAll() {
        return phoneManagerImpl.findAll();
    }

    @Override
    public void sortDor() {

        phoneManagerImpl.sortDor();
    }

    @Override
    public boolean exists(int id) {
        return false;
    }
}
