# TP7 — Communication JMS avec ActiveMQ

## 1. Objectif du TP

L'objectif de ce TP est de mettre en place une communication asynchrone entre un producteur et un consommateur à l'aide de Java Message Service (JMS) et d'ActiveMQ.

## 2. Technologies utilisées

- Java
- Maven
- ActiveMQ
- JMS
- IntelliJ IDEA

## 3. Description du projet

Le projet contient trois classes principales :

- `BrokerStarter.java` : démarre le broker ActiveMQ.
- `JMSProducer.java` : envoie un message sur le topic `TP7.Topic`.
- `JMSConsumer.java` : reçoit les messages de manière asynchrone.

## 4. Exécution du projet

1. Exécuter `BrokerStarter.java` pour démarrer le broker.
2. Exécuter `JMSConsumer.java` pour démarrer le consommateur.
3. Exécuter `JMSProducer.java` pour envoyer un message.
4. Vérifier la réception du message dans la console du consommateur.

## 5. Résultat obtenu

Le producteur envoie le message suivant :

`Hello World! From: Abir`

Le consommateur reçoit ce message sur le topic `TP7.Topic`.

## 6. Captures d'écran

Les captures d'écran seront ajoutées dans le dossier `captures`.

## 7. Conclusion

Ce TP nous a permis de comprendre la communication asynchrone avec JMS, l'utilisation d'un topic et le fonctionnement du broker ActiveMQ.