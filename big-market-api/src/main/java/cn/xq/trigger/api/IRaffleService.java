package cn.xq.trigger.api;

import cn.xq.trigger.api.dto.RaffleAwardListRequestDTO;
import cn.xq.trigger.api.dto.RaffleAwardListResponseDTO;
import cn.xq.trigger.api.dto.RaffleRequestDTO;
import cn.xq.trigger.api.dto.RaffleResponseDTO;
import cn.xq.types.model.Response;

import java.util.List;

/**
 * @description: 抽奖服务接口
 */
public interface IRaffleService {

    /**
     * 策略装配接口
     * @param strategyId 策略ID
     * @return 装配结果
     */
    Response<Boolean> strategyArmory(Long strategyId);

    /**
     * 查询策略奖品列表
     * @param  requestDTO 抽奖奖品列表查询请求参数
     * @return 奖品列表
     */
    Response<List<RaffleAwardListResponseDTO>> queryRaffleAwardList(RaffleAwardListRequestDTO requestDTO);

    /**
     * 随机抽奖接口
     * @param  requestDTO 抽奖请求参数
     * @return 抽奖结果
     */
    Response<RaffleResponseDTO> randomRaffle(RaffleRequestDTO requestDTO);
}
