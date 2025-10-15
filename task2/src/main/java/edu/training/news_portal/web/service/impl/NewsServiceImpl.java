package edu.training.news_portal.web.service.impl;

import edu.training.news_portal.web.beans.News;
import edu.training.news_portal.web.dao.DaoException;
import edu.training.news_portal.web.dao.DaoProvider;
import edu.training.news_portal.web.dao.NewsDao;
import edu.training.news_portal.web.service.NewsService;
import edu.training.news_portal.web.service.ServiceException;

import java.util.List;

public class NewsServiceImpl implements NewsService {

    private final NewsDao newsDao = DaoProvider.getInstance().getNewsDao();

    private final int MAX_AVAILABLE_TOP_NEWS = 10;

    @Override
    public List<News> takeTopNews(int count) throws ServiceException {
        if(count <= 0 || count > MAX_AVAILABLE_TOP_NEWS){
            throw new ServiceException("Error message");
        }

        try {
            return newsDao.topNews(count);
        } catch (DaoException e) {
            throw new ServiceException(e);
        }
    }
}
