package edu.training.news_portal.web.service;

import edu.training.news_portal.web.beans.RegistrationInfo;
import edu.training.news_portal.web.beans.User;

public interface UserSecurity {

    User singIn(String email, String password) throws ServiceException;

    boolean registratin(RegistrationInfo info) throws ServiceException;
}
