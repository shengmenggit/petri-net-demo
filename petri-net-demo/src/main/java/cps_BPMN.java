import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class cps_BPMN extends PetriNet {

//    public static PetriNet create_cps_BPMN() {
//        Place bM0 = new Place("b'0", 1);
//        Place b0 = new Place("b0", 0);
//        Place b1 = new Place("b1", 0);
//        Place b2 = new Place("b2", 0);
//        Place b3 = new Place("b2", 0);
//        Place b4 = new Place("b4", 0);
//        Place b5 = new Place("b5", 0);
//        Place b6 = new Place("b6", 0);
//        Place b7 = new Place("b7", 0);
//        Place b8 = new Place("b8", 0);
//        Place b9 = new Place("b9", 0);
//        Place b10 = new Place("b10", 0);
//        Place b11 = new Place("b11", 0);
//        Place b12 = new Place("b12", 0);
//        Place b13 = new Place("b13", 0);
//        Place b14 = new Place("b14", 0);
//        Place b15 = new Place("b15", 0);
//        Place b16 = new Place("b16", 0);
//        Place b17 = new Place("b17", 0);
//        Place b18 = new Place("b18", 0);
//        Place b19 = new Place("b19", 0);
//        Place b20 = new Place("b20", 0);
//        //添加的库所
//        Place b21 = new Place("b21", 0);
//        Place b22 = new Place("b22", 0);
//        Place b23 = new Place("b23", 0);
//
//        Transition eM0 = new Transition("e'0", 1);
//        Transition e0 = new Transition("e0", 1);
//        Transition e1 = new Transition("e1", 1);
//        Transition e2 = new Transition("e2", 1);
//        Transition e3 = new Transition("e3", 1);
//        Transition e4 = new Transition("e4", 1);
//        Transition e5 = new Transition("e5", 1);
//        Transition e6 = new Transition("e6", 1);
//        Transition e7 = new Transition("e7", 1);
//        Transition e8 = new Transition("e8", 2);
//        Transition e9 = new Transition("e9", 2);
//        Transition e10 = new Transition("e10", 1);
//        Transition e11 = new Transition("e11", 1);
//        Transition e12 = new Transition("e12", 1);
//        Transition e13 = new Transition("e13", 1);
//        Transition e14 = new Transition("e14", 1);
//        Transition e15 = new Transition("e15", 1);
//        //添加的变迁
//        Transition e16 = new Transition("e15", 1);
//        Transition e17 = new Transition("e15", 1);
//        Transition e18 = new Transition("e15", 1);
//
//        eM0.setData_label("De:Data De:Order");
//        eM0.setData(new ArrayList<String>(Arrays.asList("Data", "Order")));
//        e0.setData_label("Wr:Data");
//        e0.setData(new ArrayList<String>(Arrays.asList("Data")));
//        e5.setData_label("Re:Order");
//        e5.setData(new ArrayList<String>(Arrays.asList("Order")));
//        e6.setData_label("Re:Data");
//        e6.setData(new ArrayList<String>(Arrays.asList("Data")));
//        e8.setData_label("Wr:Order");
//        e8.setData(new ArrayList<String>(Arrays.asList("Order")));
//        e16.setData_label("End:Data End:Order");
//        e16.setData(new ArrayList<String>(Arrays.asList("Data,Order")));
//        e17.setData_label("End:Data End:Order");
//        e17.setData(new ArrayList<String>(Arrays.asList("Data,Order")));
//        e18.setData_label("End:Data End:Order");
//        e18.setData(new ArrayList<String>(Arrays.asList("Data,Order")));
//
//        bM0.getPos_transition().add(eM0);
//        b0.getPer_transition().add(eM0);
//        b0.getPos_transition().add(e0);
//        b1.getPer_transition().add(e0);
//        b1.getPos_transition().add(e1);
//        b1.getPos_transition().add(e2);
//        b2.getPer_transition().add(e1);
//        b2.getPos_transition().add(e3);
//        b3.getPer_transition().add(e2);
//        b3.getPos_transition().add(e4);
//        b4.getPer_transition().add(e3);
//        b4.getPer_transition().add(e4);
//        b4.getPos_transition().add(e5);
//        b5.getPer_transition().add(e5);
//        //添加的
//        b5.getPos_transition().add(e16);
//
//        b6.getPer_transition().add(eM0);
//        b6.getPos_transition().add(e6);
//        b7.getPer_transition().add(e6);
//        b7.getPos_transition().add(e7);
//        b8.getPer_transition().add(e7);
//        b8.getPos_transition().add(e8);
//        b9.getPer_transition().add(e8);
//        //添加的
//        b9.getPos_transition().add(e17);
//
//        b10.getPer_transition().add(e6);
//        b10.getPos_transition().add(e9);
//        b11.getPer_transition().add(eM0);
//        b11.getPos_transition().add(e9);
//        b12.getPer_transition().add(e9);
//        b12.getPos_transition().add(e10);
//        b13.getPer_transition().add(e10);
//        b13.getPos_transition().add(e11);
//        b14.getPer_transition().add(e11);
//        b14.getPos_transition().add(e12);
//        b15.getPer_transition().add(e11);
//        b15.getPos_transition().add(e13);
//        b16.getPer_transition().add(e12);
//        b16.getPos_transition().add(e14);
//        b17.getPer_transition().add(e13);
//        b17.getPos_transition().add(e14);
//        b18.getPer_transition().add(e14);
//        b18.getPos_transition().add(e15);
//        b19.getPer_transition().add(e15);
//        b19.getPos_transition().add(e8);
//        b20.getPer_transition().add(e15);
//        //添加的
//        b20.getPos_transition().add(e18);
//        b21.getPer_transition().add(e16);
//        b22.getPer_transition().add(e17);
//        b23.getPer_transition().add(e18);
//
//        eM0.getInputPlaces().add(bM0);
//        eM0.getOutputPlaces().add(b0);
//        eM0.getOutputPlaces().add(b6);
//        eM0.getOutputPlaces().add(b11);
//        e0.getInputPlaces().add(b0);
//        e0.getOutputPlaces().add(b1);
//        e1.getInputPlaces().add(b1);
//        e1.getOutputPlaces().add(b2);
//        e2.getInputPlaces().add(b1);
//        e2.getOutputPlaces().add(b3);
//        e3.getInputPlaces().add(b2);
//        e3.getOutputPlaces().add(b4);
//        e4.getInputPlaces().add(b3);
//        e4.getOutputPlaces().add(b4);
//        e5.getInputPlaces().add(b4);
//        e5.getOutputPlaces().add(b5);
//        e6.getInputPlaces().add(b6);
//        e6.getOutputPlaces().add(b7);
//        e6.getOutputPlaces().add(b10);
//        e7.getInputPlaces().add(b7);
//        e7.getOutputPlaces().add(b8);
//        e8.getInputPlaces().add(b8);
//        e8.getInputPlaces().add(b19);
//        e8.getOutputPlaces().add(b9);
//        e9.getInputPlaces().add(b10);
//        e9.getInputPlaces().add(b11);
//        e9.getOutputPlaces().add(b12);
//        e10.getInputPlaces().add(b12);
//        e10.getOutputPlaces().add(b13);
//        e11.getInputPlaces().add(b13);
//        e11.getOutputPlaces().add(b14);
//        e11.getOutputPlaces().add(b15);
//        e12.getInputPlaces().add(b14);
//        e12.getOutputPlaces().add(b16);
//        e13.getInputPlaces().add(b15);
//        e13.getOutputPlaces().add(b17);
//        e14.getInputPlaces().add(b16);
//        e14.getInputPlaces().add(b17);
//        e14.getOutputPlaces().add(b18);
//        e15.getInputPlaces().add(b18);
//        e15.getOutputPlaces().add(b19);
//        e15.getOutputPlaces().add(b20);
//        //添加的
//        e16.getInputPlaces().add(b5);
//        e16.getOutputPlaces().add(b21);
//        e17.getInputPlaces().add(b9);
//        e17.getOutputPlaces().add(b22);
//        e18.getInputPlaces().add(b20);
//        e18.getOutputPlaces().add(b23);
//
//        List<Place> places = Arrays.asList(bM0, b0, b1, b2, b3, b4,
//                b5, b6, b7, b8, b9, b10, b11, b12, b13, b14, b15, b16, b17,
//                b18, b19, b20, b21, b22, b23);
//        List<Transition> transitions = Arrays.asList(eM0, e0, e1, e2, e3, e4,
//                e5, e6, e7, e8, e9, e10, e11, e12, e13, e14, e15, e16, e17, e18);
//
//        return new PetriNet(places, transitions);
//    }

    public static PetriNet create_cps_BPMN(){
        //删减的MP
        Place bM0 = new Place("b'0", 1);
        Place b0 = new Place("b0", 0);
        Place b1 = new Place("b1", 0);
        Place b2 = new Place("b2", 0);
        Place b3 = new Place("b2", 0);
        Place b4 = new Place("b4", 0);
        Place b5 = new Place("b5", 0);
        Place b6 = new Place("b6", 0);
        Place b7 = new Place("b7", 0);
        Place b8 = new Place("b8", 0);
        Place b9 = new Place("b9", 0);
        Place b10 = new Place("b10", 0);

        Transition eM0 = new Transition("e'0", 1);
        Transition e0 = new Transition("e0", 1);
        Transition e1 = new Transition("e1", 1);
        Transition e2 = new Transition("e2", 1);
        Transition e3 = new Transition("e3", 2);
        Transition e4 = new Transition("e4", 1);
        Transition e5 = new Transition("e5", 1);
        Transition e6 = new Transition("e6", 1);

        eM0.setData_label("De:Data De:Order");
        eM0.setData(new ArrayList<String>(Arrays.asList("Data", "Order")));
        e0.setData_label("Wr:Data");
        e0.setData(new ArrayList<String>(Arrays.asList("Data")));
        e1.setData_label("Re:Order");
        e1.setData(new ArrayList<String>(Arrays.asList("Order")));
        e2.setData_label("Re:Data");
        e2.setData(new ArrayList<String>(Arrays.asList("Data")));
        e3.setData_label("Wr:Order");
        e3.setData(new ArrayList<String>(Arrays.asList("Order")));
        e4.setData_label("End:Data End:Order");
        e4.setData(new ArrayList<String>(Arrays.asList("Data", "Order")));
        e5.setData_label("End:Data End:Order");
        e5.setData(new ArrayList<String>(Arrays.asList("Data", "Order")));
        e6.setData_label("End:Data End:Order");
        e6.setData(new ArrayList<String>(Arrays.asList("Data", "Order")));
        bM0.getPos_transition().add(eM0);
        b0.getPer_transition().add(eM0);
        b0.getPos_transition().add(e0);
        b1.getPer_transition().add(e0);
        b1.getPos_transition().add(e1);
        b2.getPer_transition().add(e1);
        b2.getPos_transition().add(e6);
        b3.getPer_transition().add(eM0);
        b3.getPos_transition().add(e2);
        b4.getPer_transition().add(e2);
        b4.getPos_transition().add(e3);
        b5.getPer_transition().add(e3);
        b5.getPos_transition().add(e5);
        b6.getPer_transition().add(eM0);
        b6.getPer_transition().add(e2);
        b6.getPos_transition().add(e4);
        b7.getPer_transition().add(eM0);
        b7.getPer_transition().add(e2);
        b7.getPos_transition().add(e3);
        b8.getPer_transition().add(e4);
        b9.getPer_transition().add(e6);
        b10.getPer_transition().add(e5);

        eM0.getInputPlaces().add(bM0);
        eM0.getOutputPlaces().add(b0);
        eM0.getOutputPlaces().add(b3);
        eM0.getOutputPlaces().add(b6);
        e0.getInputPlaces().add(b0);
        e0.getOutputPlaces().add(b1);
        e1.getInputPlaces().add(b1);
        e1.getOutputPlaces().add(b2);
        e2.getInputPlaces().add(b3);
        e2.getOutputPlaces().add(b6);
        e2.getOutputPlaces().add(b7);
        e3.getInputPlaces().add(b4);
        e3.getInputPlaces().add(b7);
        e3.getOutputPlaces().add(b5);
        e4.getInputPlaces().add(b6);
        e4.getOutputPlaces().add(b8);
        e5.getInputPlaces().add(b5);
        e5.getOutputPlaces().add(b10);
        e6.getInputPlaces().add(b2);
        e6.getOutputPlaces().add(b9);

        List<Place> places = Arrays.asList(bM0, b0, b1, b2, b3, b4,
                b5, b6, b7, b8, b9, b10);
        List<Transition> transitions = Arrays.asList(eM0, e0, e1, e2, e3, e4,
                e5, e6);

        return new PetriNet(places, transitions);
    }

    public static void main(String[] args) {
        long stime = System.nanoTime();

        PetriNet cps_bpmn = cps_BPMN.create_cps_BPMN();
//        cps_bpmn.printPetriNet();

//      执行时间（1s）
        List<Transition> missing_data_transitions = cps_bpmn.Checking_Missing_Data(cps_bpmn.getTransitions());
        List<Transition> redundant_data_transitions = cps_bpmn.Checking_Redundant_Data(cps_bpmn.getTransitions());

        System.out.println("发生MissData错误的变迁：");
        for (Transition transition : missing_data_transitions)
            System.out.print(transition.getName()+"\n");
        System.out.println("发生RedundantData错误的变迁：");
        for (Transition transition : redundant_data_transitions)
            System.out.print(transition.getName()+"\n");
        // 结束时间
        long etime = System.nanoTime();
        // 计算执行时间
        System.out.printf("执行时长：%d 纳秒.\n", (etime - stime));
    }

}
