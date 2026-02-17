package phoneannotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;


import java.util.List;
import java.util.Scanner;
@Component
public class PhoneUi {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(MyConfigFile.class);


        PhoneManagerService dao=context.getBean(PhoneManagerService.class);

        Scanner sc= new Scanner(System.in);
        int op;
        System.out.println("\n===== PHONE MANAGEMENT =====");
        System.out.println("1. Save Phone");
        System.out.println("2. Update Phone");
        System.out.println("3. Delete Phone");
        System.out.println("4. Find By Id");
        System.out.println("5. Find All");
        System.out.println("6. Sort By DOR");
        System.out.println("0. Exit");
        do{
            op=sc.nextInt();
            switch(op)
            {
                case 1:
                    sc.nextLine();
                    System.out.println("Enter name:");
                    String name = sc.nextLine();

                    System.out.println("Enter model:");
                    String model = sc.nextLine();

                    System.out.println("Enter brand:");
                    String brand = sc.nextLine();

                    System.out.println("Enter cost:");
                    double cost = sc.nextDouble();

                    System.out.println("Enter camera MP:");
                    int camera = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter DOR (yyyy-MM-dd):");
                    String dor = sc.nextLine();

                    PhoneEntity p = new PhoneEntity(name, model, brand, cost, camera, dor);
                    dao.save(p);
                    break;

                case 2:
                    System.out.println("Enter ID to update:");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter new name:");
                    String uname = sc.nextLine();

                    System.out.println("Enter new model:");
                    String umodel = sc.nextLine();

                    System.out.println("Enter new brand:");
                    String ubrand = sc.nextLine();

                    System.out.println("Enter new cost:");
                    double ucost = sc.nextDouble();

                    System.out.println("Enter new camera MP:");
                    int ucam = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter new DOR:");
                    String udor = sc.nextLine();

                    PhoneEntity up = new PhoneEntity(uid, uname, umodel, ubrand, ucost, ucam, udor);
                    dao.updateByid(up);
                    break;

                case 3:
                    System.out.println("Enter ID to delete:");
                    int did = sc.nextInt();
                    dao.deleteByid(did);
                    break;

                case 4:
                    System.out.println("Enter ID to search:");
                    int fid = sc.nextInt();
                    PhoneEntity found = dao.findById(fid);

                    if (found != null)
                        System.out.println(found);
                    else
                        System.out.println("Phone not found");
                    break;

                case 5:
                    List<PhoneEntity> list = dao.findAll();
                    list.forEach(System.out::println);
                    break;

                case 6:
                    dao.sortDor();
                    break;


                default:
                    System.out.println("Invalid choice");
            }

        }while(op!=0);

    }
}
