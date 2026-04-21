package ming.domain.mapper;

import ming.domain.dataobject.TopicDO;

public interface TopicDOMapper {
    int deleteByPrimaryKey(Long id);

    int insert(TopicDO row);

    int insertSelective(TopicDO row);

    TopicDO selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TopicDO row);

    int updateByPrimaryKey(TopicDO row);

    String selectNameByPrimaryKey(Long id);

}