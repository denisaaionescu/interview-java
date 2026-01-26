Proiect inginerie software
==========================

Structura proiectului
----------------------

Directorul `documentation` conține toate documentele relevante pentru proiect, inclusiv specificațiile cerințelor, 
diagramele create și alte materiale de referință.

În rest, structura proiectului este cea specifică unui proiect Jakarta EE.

Tema aleasă:


Membrii echipei:
- Hrituleac Emanuel
- Ionescu Denisa
- Ivan Raoul
- Popa Alexandra


## Connecting to Database
___________________________________________________

1. Ensure you have `mysql-connector-j-8.0.31.jar` in your GlassFish `domain1/lib` folder.
2. Follow instructions in the database lab.

>ONLY THE INSTRUCIONS THAT DEAL WITH THE GLASSFISH SERVER SETTINGS

Where you have to input custom data, see the following screenshots(they are taken in the edit view after creating the resources, the creation view might be a bit different)

>Watch out for typos, everything has to match exactly.

#### JDBC Connection Pool
![JDBC Connection Pool](documentation/images/jdbc-connection-pool.png)
![JDBC Connection Pool Properties](documentation/images/jdbc-connection-pool-properties.png)

#### JDBC Resource
![JDBC Resource](documentation/images/jdbc-resource.png)


## Creating security realm
___________________________________________________

1. Follow instructions in the security lab. ONLY THOSE FOR THE SECURITY REALM CREATION.

Where you have to input custom data, see the following screenshots(they are taken in the edit view after creating the resources, the creation view might be a bit different)
>USER TABLE CHANGED TO `approved_users`

![Security Realm](documentation/images/security-realm.png)