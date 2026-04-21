package ming.core;


import ming.core.common.Result;

public interface IDGen {
    Result get(String key);
    boolean init();
}
