import {deleted, get, post, put} from "@/api/client";

/**
 * 查询分页列表
 * @param  data
 */
export const getArticlePage = (data) => {
    return post(`/article/page`, data);
};



/**
 * 查询分页列表
 * @param  data
 */
export const pageMyCollect = (data) => {
    return post(`/article/pageMyCollect`, data);
};
/**
 * 修改Article
 * @param  Article
 */
export const updateArticle = (data) => {
    return post("/article/updateById", data);
};

/**
 * 添加信息
 * @param  Article
 */
export const addArticle = (data) => {
    return post("/article/save", data);
};
/**
 * 删除
 * @param  id
 */
export const deletedArticle = (data) => {
    return deleted("/article/delete", data);
};

/**
 * 根据id查询
 * @param  id
 */
export const getArticleById = (id) => {
    return get(`/article/detail`, {id});
};

// 分类id查询
export const sortArticle = (currentCategory) => {
    return get(`/article/sortArticle`, {currentCategory});
};

export const select = () => {
    return get(`/article/select`, );
}

/**
 * 查询全部列表
 */
export const getArticleList = () => {
    return get(`/article/list`);
};

/**
 * 收藏文章
 */

export const collectionArticle = (articleId) => {
    return get(`/article/collectionArticle`,{articleId});
};

/**
 * 取消收藏文章
 */

export const unCollectionArticle = (articleId) => {
    return get(`/article/unCollectionArticle`,{articleId});
};
