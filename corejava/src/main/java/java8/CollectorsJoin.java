//package java8;
//
//import java.util.Arrays;
//import java.util.List;
//import java.util.stream.Collectors;
//
//public class CollectorsJoin {
//
//    public static void main(String[] args){
//
//        List<Integer> salries= Arrays.asList(200,8990,2877);
//        intSummaryStatistics result=salries.stream().collect(Collectors.summarizingInt(Integer::intValue));
//        System.out.println("Count:"+result.getCount());
//        System.out.println("sum:" +result.getSum());
//
//        System.out.println("Min:"+result.getMIn());
//        System.out.println("Max:"+result.getMax());
//        System.out.println("Average:"+result.getAverage());
//
//
//
//
//    }
//}
