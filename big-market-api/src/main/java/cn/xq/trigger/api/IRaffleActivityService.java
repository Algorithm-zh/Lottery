package cn.xq.trigger.api;

import cn.xq.trigger.api.dto.ActivityDrawRequestDTO;
import cn.xq.trigger.api.dto.ActivityDrawResponseDTO;
import cn.xq.trigger.api.dto.UserActivityAccountRequestDTO;
import cn.xq.trigger.api.dto.UserActivityAccountResponseDTO;
import cn.xq.types.model.Response;

/**
 * @description: 抽奖活动服务
 */
public interface IRaffleActivityService {

    /**
     * 活动装配，数据预热缓存
     * @param activityId 活动ID
     * @return 装配结果
     */
    Response<Boolean> armory(Long activityId);

    /**
     * 活动抽奖接口
     * @param request 请求对象
     * @return 返回接口
     */
    Response<ActivityDrawResponseDTO> draw(ActivityDrawRequestDTO request);


    /**
     * 日历签到返利接口
     * @param userId 用户id
     * @return 签到获得
     */
    Response<Boolean> calendarSignRebate(String userId);


    /**
     * 判断是否日历签到返利接口
     * @param userId 用户id
     * @return 签到结果
     */
    Response<Boolean> isCalendarSignRebate(String userId);


    /**
     * 查询用户剩余抽奖次数接口
     * @param request
     * @return 剩余结果
     */
    Response<UserActivityAccountResponseDTO> queryUserActivityAccount(UserActivityAccountRequestDTO request);
}
