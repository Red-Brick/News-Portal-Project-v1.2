package edu.training.news_portal.web.listeners;

import edu.training.news_portal.web.pool.ConnectionPool;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import edu.training.news_portal.web.pool.ConnectionPool;
import jakarta.servlet.annotation.WebListener;

import java.sql.SQLException;

@WebListener
public class ConnectionPoolListener implements ServletContextListener {
    public void contextInitialized(ServletContextEvent sce) {

        try {
            ConnectionPool poll = ConnectionPool.getFirstInstance("jdbc:mysql://localhost:3306/nova_news_4?useSSL=false&allowPublicKeyRetrieval=true","root","admin",5);

        }catch (SQLException e){
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void contextDestroyed(ServletContextEvent sce) {
        try {
            ConnectionPool.getInstance().close();

        }catch (SQLException e){
            //error
        }
    }
}
