package io.agentscope.examples.hitlchat.utils;

import io.agentscope.core.ReActAgent;
import io.agentscope.core.message.Msg;
import io.agentscope.core.model.OpenAIChatModel;

public class AgentUtils {

    public static ReActAgent.Builder openAiAgentBuilder(String name, String sysPrompt) {
        ReActAgent.Builder builder = ReActAgent.builder()
                .name(name)
                .sysPrompt(sysPrompt)
                .model(OpenAIChatModel.builder()
                        .apiKey("sk-5d6811960eb7582a3e2787a70486d784")
                        .baseUrl("https://apis.iflow.cn/v1")
                        .modelName("Qwen3-Max")
                        .build()
                );
        return builder;
    }

    public static ReActAgent buildAgent(String name, String sysPrompt) {
        ReActAgent agent =
                openAiAgentBuilder(name, sysPrompt).build();
        return agent;
    }

    public static String callBlock(ReActAgent agent, String content){
        System.out.println("【用户】" + content);
        Msg block = agent.call(Msg.builder()
                        .textContent(content)
                        .build())
                .block();
        String res = block.getTextContent();
        System.out.println("【助手】" + res);
        return res;
    }
}
