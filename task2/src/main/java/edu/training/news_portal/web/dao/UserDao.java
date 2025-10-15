package edu.training.news_portal.web.dao;

import edu.training.news_portal.web.beans.RegistrationInfo;
import edu.training.news_portal.web.beans.User;

public interface UserDao {

    User checkCredentials(String login, String password) throws DaoException;
    boolean registration(RegistrationInfo info) throws DaoException, ClassNotFoundException;
}
