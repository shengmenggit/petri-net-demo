import javax.xml.crypto.Data;
import java.awt.geom.FlatteningPathIterator;
import java.util.*;
import java.util.stream.Collectors;

// 库所类
class Place {
    private String name;
    private int tokens;
    private List<Transition> per_transition;
    private List<Transition> pos_transition;

    public Place(String name, int tokens) {
        this.name = name;
        this.tokens = tokens;
        this.per_transition = new ArrayList<>(); // 初始化前置变迁列表
        this.pos_transition = new ArrayList<>(); // 初始化后置变迁列表
    }

    public Place() {
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTokens() {
        return tokens;
    }

    public void setTokens(int tokens) {
        this.tokens = tokens;
    }

    public List<Transition> getPer_transition() {
        return per_transition;
    }

    public void setPer_transition(List<Transition> per_transition) {
        this.per_transition = per_transition;
    }

    public List<Transition> getPos_transition() {
        return pos_transition;
    }

    public void setPos_transition(List<Transition> pos_transition) {
        this.pos_transition = pos_transition;
    }
}

// 变迁类
class Transition extends Place {
    private String name;
    private int need_tokens;
    private List<Place> inputPlaces;
    private List<Place> outputPlaces;
    private List<Transition> weak_local_configuration;

    private String data_label;
    private List<String> data;

    public Transition(String name, int need_tokens) {
        this.name = name;
        this.need_tokens = need_tokens;
        this.inputPlaces = new ArrayList<>();
        this.outputPlaces = new ArrayList<>();
        this.data_label = new String();
        this.data = new ArrayList<>();
        this.weak_local_configuration = new ArrayList<>();
    }

    public Transition() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNeed_tokens() {
        return need_tokens;
    }

    public void setNeed_tokens(int need_tokens) {
        this.need_tokens = need_tokens;
    }

    public List<Place> getInputPlaces() {
        return inputPlaces;
    }

    public void setInputPlaces(List<Place> inputPlaces) {
        this.inputPlaces = inputPlaces;
    }

    public List<Place> getOutputPlaces() {
        return outputPlaces;
    }

    public void setOutputPlaces(List<Place> outputPlaces) {
        this.outputPlaces = outputPlaces;
    }

    public String getData_label() {
        return data_label;
    }

    public void setData_label(String data_label) {
        this.data_label = data_label;
    }

    public List<Transition> getWeak_local_configuration() {
        return weak_local_configuration;
    }

    public void setWeak_local_configuration(List<Transition> weak_local_configuration) {
        this.weak_local_configuration = weak_local_configuration;
    }

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }

    public boolean canFire() {
        // 检查所有输入库所是否有足够的令牌
        for (Place place : inputPlaces) {
            if (place.getTokens() < this.need_tokens) {
                return false;
            }
        }
        return true;
    }


    public void fire() {
        // 激活变迁，从输入库所移除令牌，添加到输出库所
        if (canFire()) {
            inputPlaces.forEach(place -> {
                place.setTokens(place.getTokens() - this.need_tokens);
            });
            outputPlaces.forEach(place -> {
                place.setTokens(place.getTokens() + 1); // 假设每个输出库所只添加一个令牌
            });
        }
    }

}

// Petri 网类
public class PetriNet extends Transition {
    private List<Place> places;
    private List<Transition> transitions;

    public PetriNet() {
    }

    public PetriNet(List<Place> places, List<Transition> transitions) {
        this.places = places;
        this.transitions = transitions;
    }

    public List<Place> getPlaces() {
        return places;
    }

    public void setPlaces(List<Place> places) {
        this.places = places;
    }

    public List<Transition> getTransitions() {
        return transitions;
    }

    public void setTransitions(List<Transition> transitions) {
        this.transitions = transitions;
    }

    public void addPlace(String name, int tokens, List<Transition> per_transition, List<Transition> pos_transition) {
        Place place = new Place(name, tokens);
        place.setPer_transition(per_transition);
        place.setPos_transition(pos_transition);
        List<Place> places = getPlaces();
        places.add(place);
        setPlaces(places);
    }

    public void addTransition(String name, int need_tokens, List<Place> inputPlaces, List<Place> outputPlaces) {
        Transition transition = new Transition(name, need_tokens);
        transition.setInputPlaces(inputPlaces);
        transition.setOutputPlaces(outputPlaces);
        List<Transition> transitions = getTransitions();
        transitions.add(transition);
        setTransitions(transitions);
    }

    public void printPetriNet() {
        for (Place place : places) {
            System.out.print("Place: " + place.getName() + ", Tokens: " + place.getTokens() + " ");
            System.out.print(", 前集：");
            for (Transition transition : place.getPer_transition()) {
                System.out.print(transition.getName() + " ");
            }
            System.out.print(", 后集：");
            for (Transition transition : place.getPos_transition()) {
                System.out.print(transition.getName() + " ");
            }
            System.out.println();
        }
        for (Transition transition : transitions) {
            System.out.print("Transition: " + transition.getName() + " with input places: ");
            for (Place place : transition.getInputPlaces()) {
                System.out.print(place.getName() + " ");
            }
            System.out.print(" and output places: ");
            for (Place place : transition.getOutputPlaces()) {
                System.out.print(place.getName() + " ");
            }
            System.out.println();
        }
    }

    public boolean comparePartialLists(List<String> list1, List<String> list2) {
        List<String> tempList = new ArrayList<String>(list1);
        tempList.retainAll(list2);
        return !tempList.isEmpty();
    }

    public List<Transition> Data_Adjacent(Transition e) {
        List<Transition> e_data_adjacent = new ArrayList<>();
        List<Transition> E1 = new ArrayList<Transition>(Arrays.asList(e));
        while (!E1.isEmpty()) {
            List<Transition> toRemove = new ArrayList<>();
            List<Transition> toAdd = new ArrayList<>();
            for (Transition e1 : E1) {
                List<Transition> E2 = new ArrayList<>();
                for (Place place : e1.getInputPlaces()) {
                    E2.addAll(place.getPer_transition());
                }
                toRemove.add(e1);
                for (Transition e2 : E2) {
                    if ((!E1.contains(e2) || toRemove.contains(e2)) && !e_data_adjacent.contains(e2)) {
                        if (!e2.getData_label().equals("") && comparePartialLists(e.getData(), e2.getData())) {
//                            List<String> S = new ArrayList<>(e.getData());
//                            S.retainAll(e2.getData());
                            e_data_adjacent.add(e2);
                        } else toAdd.add(e2);
                    }
                }
            }
            E1.removeAll(toRemove);
            E1.addAll(toAdd);
        }
        return e_data_adjacent;
    }

//    public List <Transition> Operate_Adjacent(Transition e){
//        List<Transition> e_operate_adjacent = new ArrayList<>();
//        List<Transition> E1 = new ArrayList<Transition>(Arrays.asList(e));
//        while (!E1.isEmpty()) {
//            List<Transition> toRemove = new ArrayList<>();
//            List<Transition> toAdd = new ArrayList<>();
//            for (Transition e1 : E1) {
//                List<Transition> E2 = new ArrayList<>();
//                for (Place place : e1.getInputPlaces()) {
//                    E2.addAll(place.getPer_transition());
//                }
//                toRemove.add(e1);
//                for (Transition e2 : E2) {
//                    if ((!E1.contains(e2) || toRemove.contains(e2)) && !e_operate_adjacent.contains(e2)) {
//                        if ((e.getData_label().contains("Wr")&&e2.getData_label().contains("Wr"))||
//                                (e.getData_label().contains("De")&&e2.getData_label().contains("De"))||
//                                (e.getData_label().contains("Re")&&e2.getData_label().contains("Re"))) {
//                            e_operate_adjacent.add(e2);
//                        } else toAdd.add(e2);
//                    }
//                }
//            }
//            E1.removeAll(toRemove);
//            E1.addAll(toAdd);
//        }
//        return e_operate_adjacent;
//    }

    public List<Transition> Checking_Missing_Data(List<Transition> all_transitions) {
        List<Transition> E_miss = new ArrayList<>();
        for (Transition e : all_transitions) {
            if (e.getData_label().contains("R") || e.getData_label().contains("De")) {
                List<Transition> S = Data_Adjacent(e);
                if (S != null) {
                    for (Transition e0 : S) {
                        if (e0.getData_label().contains("De"))
                            E_miss.add(e);
                    }
                }
            }
        }
        return E_miss;
    }

    public List<Transition> Checking_Redundant_Data(List<Transition> all_transitions) {
        List<Transition> E_redundant = new ArrayList<>();
        for (Transition e : all_transitions) {
            if (e.getData_label().contains("De")) {
                List<Transition> S = Data_Adjacent(e);
                if (S != null) {
                    for (Transition e0 : S) {
                        if (e0.getData_label().contains("Wr"))
                            E_redundant.add(e0);
                    }
                }
            } else if (e.getData_label().contains("End")) {
                Transition e_temp1 = new Transition();
                e_temp1.setInputPlaces(e.getInputPlaces());
                e_temp1.setOutputPlaces(e.getOutputPlaces());
                Transition e_temp2 = new Transition();
                e_temp2.setInputPlaces(e.getInputPlaces());
                e_temp2.setOutputPlaces(e.getOutputPlaces());

                e_temp1.setData_label("End:" + e.getData().get(0));
                e_temp1.setData(new ArrayList<String>(Arrays.asList(e.getData().get(0))));

                e_temp2.setData_label("End:" + e.getData().get(1));
                e_temp2.setData(new ArrayList<String>(Arrays.asList(e.getData().get(1))));

                List<Transition> S1 = Data_Adjacent(e_temp1);
                List<Transition> S2 = Data_Adjacent(e_temp2);

                if (S1 != null) {
                    for (Transition e0 : S1) {
                        if (e0.getData_label().contains("Wr:" + e_temp1.getData().get(0)))

                            E_redundant.add(e0);
                    }
                }

                if (S2 != null) {
                    for (Transition e0 : S2) {
                        if (e0.getData_label().contains("Wr:" + e_temp2.getData().get(0)))
                            E_redundant.add(e0);
                    }
                }
            }
        }
        return E_redundant.stream().distinct().collect(Collectors.toList());
    }

    public List<Transition> Checking_Lost_Data(List<Transition> all_transitions) {
        List<Transition> E_lost = new ArrayList<>();
        for (Transition e : all_transitions) {
            if (e.getData_label().contains("Wr")) {
                List<Transition> S = Data_Adjacent(e);
                if (S != null) {
                    for (Transition e0 : S) {
                        if (e0.getData_label().contains("Wr")) {
                            boolean isLost = true;
                            if (e.getData_label().contains("Re:")) {
                                String Data = e0.getData_label().substring(e0.getData_label().indexOf("Wr:") + 3);
                                if (e.getData_label().contains("Re:" + Data)) {
                                    isLost = false;
                                }
                            }
                            if (isLost)
                                E_lost.add(e);
                        }
                    }
                }
            }
        }
        return E_lost;
    }

}

//    public static void main(String[] args) {
//
////        Place P1 = new Place("P1", 1);
////        Place P2 = new Place("P2", 0);
////        Place P3 = new Place("P3", 0);
////
////
////        Transition T1 = new Transition("T1", 1);
////
////        List<Transition> transition1 = new ArrayList<>();
////        transition1.add(T1);
////        P1.setPos_transition(transition1);
////        P2.setPer_transition(transition1);
////        P3.setPer_transition(transition1);
////
////        List<Place> places1 = new ArrayList<>();
////        places1.add(P1);
////        T1.setInputPlaces(places1);
////        List<Place> places2 = new ArrayList<>();
////        places2.add(P2);
////        places2.add(P3);
////        T1.setOutputPlaces(places2);
////
////        List<Place> places0 = new ArrayList<>();
////        places0.add(P1);
////        places0.add(P2);
////        places0.add(P3);
////
////        List<Transition> transitions0 = new ArrayList<>();
////        transitions0.add(T1);
////
////        PetriNet petriNet = new PetriNet(places0, transitions0);
////
////        petriNet.printPetriNet();
//        //开始时间
//        long stime = System.nanoTime();
//
//        PetriNet hcpSmp = HCPSmp.createHCPSmp();
////        PetriNet cps_BPMN = cps_BPMN;
////        hcpSmp.printPetriNet();
//
////        // 执行时间（1s）
//        List<Transition> missing_data_transitions = hcpSmp.Checking_Missing_Data(hcpSmp.getTransitions());
//        List<Transition> redundant_data_transitions = hcpSmp.Checking_Redundant_Data(hcpSmp.getTransitions());
//
//        System.out.println("发生MissData错误的变迁：");
//        for (Transition transition : missing_data_transitions)
//            System.out.print(transition.getName()+"\n");
//        System.out.println("发生RedundantData错误的变迁：");
//        for (Transition transition : redundant_data_transitions)
//            System.out.print(transition.getName()+"\n");
//        // 结束时间
//        long etime = System.nanoTime();
//        // 计算执行时间
//        System.out.printf("执行时长：%d 纳秒.\n", (etime - stime));
//
//    }
