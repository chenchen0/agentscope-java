package io.agentscope.examples.hitlchat;

import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.StrUtil;
import io.agentscope.core.ReActAgent;
import io.agentscope.core.message.Msg;
import io.agentscope.core.model.OpenAIChatModel;
import io.agentscope.examples.hitlchat.tools.ReportTool;

import java.io.IOException;
import java.util.List;

public class Test {


    private static void base() throws IOException {
        ReActAgent agent =
                ReActAgent.builder()
                        .name("Test")
                        .sysPrompt("你是一个名为小达的助手")
                        .model(OpenAIChatModel.builder()
//                                .apiKey(ExampleUtils.getOpenAIApiKey())
                                .apiKey("sk-5d6811960eb7582a3e2787a70486d784")
                                .baseUrl("https://apis.iflow.cn/v1")
                                .modelName("Qwen3-Max")
                                .build()
                        )
                        .build();
        Msg block = agent.call(Msg.builder()
                        .textContent("现在几点了？")
                        .build())
                .block();
        System.out.println(block.getTextContent());
    }

    private static void choiceReport(){
        new ReportTool().choiceReport(ListUtil.toList(
                "D:\\ai\\data\\report\\宜昌行报表.csv",
                "D:\\ai\\data\\report\\省行报表.csv"
        ), "查询宜昌存款金额");
    }

    private static void readAndOrganize(String query){
        new ReportTool().readAndOrganize("D:\\ai\\data\\report\\宜昌行报表.csv", query);
    }

    private static void listAllReport(){
        List<String> files = new ReportTool().listAllReport();
        System.out.println(StrUtil.join("\n", files));
//        String res = new ReportTool().listAllReport();
//        System.out.println(res);
    }

    public static void main(String[] args) throws Exception {
        //base();
//        choiceRepo();
//        readAndOrganize("查询宜昌存款金额");
//        readAndOrganize("查询枝江和宜都的贷款金额");
//        readAndOrganize("查询枝江和宜都的贷款金额，并计算占其在分行的占比");
//        readAndOrganize("查询存款和贷款最高的支行");
        listAllReport();
    }

}
