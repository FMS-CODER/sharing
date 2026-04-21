package ming.domain.mapper;


import ming.domain.dataobject.UserRoleDO;
import ming.domain.dataobject.UserRoleDOExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserRoleDOMapper {
    long countByExample(UserRoleDOExample example);

    int deleteByExample(UserRoleDOExample example);

    int deleteByPrimaryKey(Long id);

    int insert(UserRoleDO row);

    int insertSelective(UserRoleDO row);

    List<UserRoleDO> selectByExample(UserRoleDOExample example);

    UserRoleDO selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("row") UserRoleDO row, @Param("example") UserRoleDOExample example);

    int updateByExample(@Param("row") UserRoleDO row, @Param("example") UserRoleDOExample example);

    int updateByPrimaryKeySelective(UserRoleDO row);

    int updateByPrimaryKey(UserRoleDO row);
}