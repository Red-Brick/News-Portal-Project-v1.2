package edu.training.news_portal.web.dao;

import edu.training.news_portal.web.beans.News;

import java.util.List;

public interface NewsDao {

    List<News> topNews(int count)throws DaoException;
}
