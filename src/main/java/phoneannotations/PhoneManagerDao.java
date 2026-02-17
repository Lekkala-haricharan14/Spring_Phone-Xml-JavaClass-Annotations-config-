package phoneannotations;

import java.util.List;

public interface PhoneManagerDao {
    void save(PhoneEntity p);
    void updateByid(PhoneEntity p);
    void deleteByid(int id);
    PhoneEntity findById(int id);
    List<PhoneEntity> findAll();
    void sortDor();
    boolean exists(int id);
}
