package cn.xq.trigger.api;

import cn.xq.types.model.Response;

/**
 * @description: TODO
 */
public interface IDCCService {

    Response<Boolean> updateConfig(String key, String value);
}
