import java.util.HashMap;

public class VisitCounter{
    public static void main(String[] args) throws InterruptedException{

        HashMap<String, Integer> visits = new HashMap<>();
        visits.put("home",    0);
        visits.put("about",   0);
        visits.put("contact", 0);

        Thread user1 = new Thread(() -> {
            visits.merge("home",  1, Integer::sum);
            visits.merge("about", 1, Integer::sum);
        });
        Thread user2 = new Thread(() -> {
            visits.merge("home",1,Integer::sum);
            visits.merge("contact",1,Integer::sum);
        });
        user1.start();
        user2.start();
        user1.join();
        user2.join();

        System.out.println(visits);
    }
}
