import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.DeliveryMode;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSProducer {

    public static void main(String[] args) {
        Connection connection = null;
        Session session = null;
        MessageProducer producer = null;

        try {
            String brokerURL = "tcp://localhost:61616";
            String nomExpediteur = "Abir";

            ConnectionFactory factory =
                    new ActiveMQConnectionFactory(brokerURL);

            connection = factory.createConnection();
            connection.start();

            session = connection.createSession(
                    true, Session.AUTO_ACKNOWLEDGE);

            Topic topic = session.createTopic("TP7.Topic");

            producer = session.createProducer(topic);
            producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);

            TextMessage message = session.createTextMessage(
                    "Hello World! From: " + nomExpediteur);

            producer.send(message);
            session.commit();

            System.out.println("Message envoye avec succes !");
            System.out.println("Contenu : " + message.getText());

        } catch (Exception e) {
            System.err.println("Erreur du producteur JMS :");
            e.printStackTrace();

        } finally {
            try {
                if (producer != null) producer.close();
                if (session != null) session.close();
                if (connection != null) connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}