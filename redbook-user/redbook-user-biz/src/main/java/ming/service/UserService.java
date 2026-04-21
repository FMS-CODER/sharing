package ming.service;

import ming.dto.req.FindUserByIdReqDTO;
import ming.dto.req.FindUserByPhoneReqDTO;
import ming.dto.req.RegisterUserReqDTO;
import ming.dto.req.UpdateUserPasswordReqDTO;
import ming.dto.resq.FindUserByIdRspDTO;
import ming.dto.resq.FindUserByPhoneRspDTO;
import ming.dto.resq.FindUsersByIdsReqDTO;
import ming.model.vo.UpdateUserInfoReqVO;
import ming.response.Response;

import java.util.List;


/**
 * @description: 用户业务
 */
public interface UserService {
    /**
     * 批量根据用户 ID 查询用户信息
     *
     * @param findUsersByIdsReqDTO
     * @return
     */
    Response<List<FindUserByIdRspDTO>> findByIds(FindUsersByIdsReqDTO findUsersByIdsReqDTO);
    /**
     * 更新用户信息
     *
     * @param updateUserInfoReqVO
     * @return
     */
    Response<?> updateUserInfo(UpdateUserInfoReqVO updateUserInfoReqVO);
    /**
     * 用户注册
     *
     * @param registerUserReqDTO
     * @return
     */
    Response<Long> register(RegisterUserReqDTO registerUserReqDTO);


    /**
     * 根据手机号查询用户信息
     *
     * @param findUserByPhoneReqDTO
     * @return
     */
    Response<FindUserByPhoneRspDTO> findByPhone(FindUserByPhoneReqDTO findUserByPhoneReqDTO);
    /**
     * 更新密码
     *
     * @param updateUserPasswordReqDTO
     * @return
     */
    Response<?> updatePassword(UpdateUserPasswordReqDTO updateUserPasswordReqDTO);
    /**
     * 根据用户 ID 查询用户信息
     *
     * @param findUserByIdReqDTO
     * @return
     */
    Response<FindUserByIdRspDTO> findById(FindUserByIdReqDTO findUserByIdReqDTO);
}
