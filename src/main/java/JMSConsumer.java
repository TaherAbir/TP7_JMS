import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.Message;
import javax.jms.MessageConsumer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

import org.apache.activemq.ActiveMQConnectionFactory;

public class JMSConsumer {

    public static void main(String[] args) {
        Connection connection = null;
        Session session = null;
        MessageConsumer consumer = null;

        try {
            ConnectionFactory factory =
                    new ActiveMQConnectionFactory("tcp://localhost:61616");

            connection = factory.createConnection();

            session = connection.createSession(
                    false, Session.AUTO_ACKNOWLEDGE);

            Topic topic = session.createTopic("TP7.Topic");

            consumer = session.createConsumer(topic);

            consumer.setMessageListener((Message message) -> {
                try {
                    if (message instanceof TextMessage) {
                        TextMessage textMessage = (TextMessage) message;
                        System.out.println(
                                "Message recu : " + textMessage.getText());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });

            connection.start();

            System.out.println("JMSConsumer demarre !");
            System.out.println("En attente des messages sur TP7.Topic...");

        } catch (Exception e) {
            System.err.println("Erreur du consommateur JMS :");
            e.printStackTrace();
        }
    }
}