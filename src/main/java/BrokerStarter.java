import org.apache.activemq.broker.BrokerService;

public class BrokerStarter {

    public static void main(String[] args) {
        try {
            BrokerService broker = new BrokerService();

            broker.setBrokerName("CampusJMSBroker");
            broker.setPersistent(false);
            broker.setUseJmx(true);

            broker.addConnector("tcp://0.0.0.0:61616");

            broker.start();

            System.out.println("Broker ActiveMQ demarre avec succes !");
            System.out.println("Adresse : tcp://localhost:61616");

            broker.waitUntilStopped();

        } catch (Exception e) {
            System.err.println("Erreur lors du demarrage du broker :");
            e.printStackTrace();
        }
    }
}