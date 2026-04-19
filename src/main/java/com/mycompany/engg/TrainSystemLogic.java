package com.mycompany.engg;

public class TrainSystemLogic {
    
    public double calculatePrice(String type, int age, boolean isStudent) {
        double base = 20.0;
        if (age < 10) return 0.0;
        if (type.equalsIgnoreCase("VIP")) base = 50.0;
        if (isStudent) return base * 0.8;
        return base;
    }

    public boolean checkTimeConflict(String time1, String time2) {
        // منطق بسيط للتحقق من التعارض (يمكن تطويره لمقارنة الساعات)
        return time1.equals(time2);
    }

    public void printMaintenanceSchedule() {
        System.out.println("Maintenance Schedule: Weekly on Friday 02:00 AM");
    }
}