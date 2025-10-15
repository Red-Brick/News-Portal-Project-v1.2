package edu.training.news_portal.web.service.impl;

import edu.training.news_portal.web.beans.RegistrationInfo;
import edu.training.news_portal.web.beans.User;
import edu.training.news_portal.web.dao.DaoException;
import edu.training.news_portal.web.dao.DaoProvider;
import edu.training.news_portal.web.dao.UserDao;
import edu.training.news_portal.web.service.ServiceException;
import edu.training.news_portal.web.service.UserSecurity;

public class NewsPortalUserSecurity implements UserSecurity {

    private final UserDao userDao = DaoProvider.getInstance().getUserDao();

    @Override
    public User singIn(String email, String password) throws ServiceException {
        try {
            return userDao.checkCredentials(email,password);
        }catch (DaoException e){
            throw new ServiceException(e);
        }
    }

    @Override
    public boolean registratin(RegistrationInfo info) throws ServiceException {
        // валидация параметров
        try {
            return userDao.registration(info);
        }catch (DaoException e){
            throw new ServiceException(e);
        }catch (ClassNotFoundException e){
            throw new ServiceException(e);
        }
    }
}
