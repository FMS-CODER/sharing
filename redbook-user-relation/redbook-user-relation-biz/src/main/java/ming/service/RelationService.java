package ming.service;


import ming.model.vo.FindFollowingListReqVO;
import ming.model.vo.FindFollowingUserRspVO;
import ming.model.vo.FollowUserReqVO;
import ming.model.vo.UnfollowUserReqVO;
import ming.response.PageResponse;
import ming.response.Response;

/**
 * @author: 犬小哈
 * @date: 2024/4/7 15:41
 * @version: v1.0.0
 * @description: 关注业务
 **/
public interface RelationService {


    /**
     * 查询关注列表
     * @param findFollowingListReqVO
     * @return
     */
    PageResponse<FindFollowingUserRspVO> findFollowingList(FindFollowingListReqVO findFollowingListReqVO);

    /**
     * 关注用户
     * @param followUserReqVO
     * @return
     */
    Response<?> follow(FollowUserReqVO followUserReqVO);
    /**
     * 取关用户
     * @param unfollowUserReqVO
     * @return
     */
    Response<?> unfollow(UnfollowUserReqVO unfollowUserReqVO);

}
