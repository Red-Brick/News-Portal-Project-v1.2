package edu.training.news_portal.web.service;

import edu.training.news_portal.web.beans.News;

import java.util.List;

public interface NewsService {
    List<News> takeTopNews(int count) throws ServiceException;

}
