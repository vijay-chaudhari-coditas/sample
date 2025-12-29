package sample;

import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class ExpectedPaymentSetting {
    LocalDateTime paymentCreationDate;
    LocalDateTime expectedPaymentDate;
    LocalDateTime settlementStartDate;
    LocalDateTime settlementEndDate;

    public ExpectedPaymentSetting() {
    }

    public ExpectedPaymentSetting(LocalDateTime orderCreationDate, LocalDateTime expectedPaymentDate, LocalDateTime settlementStartDate, LocalDateTime settlementEndDate) {
        this.paymentCreationDate = orderCreationDate;
        this.expectedPaymentDate = expectedPaymentDate;
        this.settlementStartDate = settlementStartDate;
        this.settlementEndDate = settlementEndDate;
    }

    public LocalDateTime getPaymentCreationDate() {
        return paymentCreationDate;
    }

    public void setPaymentCreationDate(LocalDateTime paymentCreationDate) {
        this.paymentCreationDate = paymentCreationDate;
    }

    public LocalDateTime getExpectedPaymentDate() {
        return expectedPaymentDate;
    }

    public void setExpectedPaymentDate(LocalDateTime expectedPaymentDate) {
        this.expectedPaymentDate = expectedPaymentDate;
    }

    public LocalDateTime getSettlementStartDate() {
        return settlementStartDate;
    }

    public void setSettlementStartDate(LocalDateTime settlementStartDate) {
        this.settlementStartDate = settlementStartDate;
    }

    public LocalDateTime getSettlementEndDate() {
        return settlementEndDate;
    }

    public void setSettlementEndDate(LocalDateTime settlementEndDate) {
        this.settlementEndDate = settlementEndDate;
    }
}

public class MarketplaceTest {
    public static void main(String[] args) {
        List<PaymentSetting> paymentSettingList = new ArrayList<>();
        LocalDateTime fundTransferDate = LocalDateTime.of(2023, 9, 22, 0, 0);

        paymentSettingList.add(new PaymentSetting(1L, "coditas-llp", 123L, 10, 1, 10, "paid"));
        paymentSettingList.add(new PaymentSetting(2L, "coditas-llp", 123L, 10, 11, 20, "paid"));
        paymentSettingList.add(new PaymentSetting(3L, "coditas-llp", 123L, 10, 21, 31, "paid"));

        paymentSettingList.add(new PaymentSetting(4L, "coditas-llp", 123L, 5, 1, 15, "refund"));
        paymentSettingList.add(new PaymentSetting(4L, "coditas-llp", 123L, 5, 16, 31, "refund"));

        Map<String, PaymentSetting> settingsMap = new HashMap<>();
        settingsMap.put("paid", paymentSettingList.get(0));
        settingsMap.put("refund", paymentSettingList.get(0));

        Map<String, ExpectedPaymentSetting> expectedPaymentSettingMap = new HashMap<>();
        String[] transactionTypes = {"paid", "refund", "claims", "fees", "taxes"};
       for(PaymentSetting paymentSetting: paymentSettingList) {
           int lastDayOfMonth = Math.min(paymentSetting.getEndingDay(), fundTransferDate.toLocalDate().lengthOfMonth());
           LocalDateTime startDate = fundTransferDate.withDayOfMonth(paymentSetting.getStartingDay());
           LocalDateTime endDate = fundTransferDate.withDayOfMonth(lastDayOfMonth);

           if((fundTransferDate.isEqual(startDate) || fundTransferDate.isAfter(startDate)) &&
           fundTransferDate.isEqual(endDate) || fundTransferDate.isBefore(endDate)) {
               LocalDateTime expectedPaymentDate = endDate.plusDays(paymentSetting.getNoOfDays());
               LocalDateTime paymentCreationDate = endDate.plusDays(1);
               expectedPaymentSettingMap.put(paymentSetting.getTransactionType(), new ExpectedPaymentSetting(paymentCreationDate, expectedPaymentDate, paymentCreationDate, expectedPaymentDate));
           }
       }
       for(String transactionType: transactionTypes) {
           if(!expectedPaymentSettingMap.containsKey(transactionType)) {
               LocalDateTime startOfMonth = fundTransferDate.with(TemporalAdjusters.firstDayOfMonth());
               LocalDateTime midOfTheMonth = startOfMonth.plusDays(14);
               LocalDateTime endOfTheMonth = fundTransferDate.with(TemporalAdjusters.lastDayOfMonth());
               if((fundTransferDate.isEqual(startOfMonth) || fundTransferDate.isAfter(startOfMonth)) &&
                       fundTransferDate.isEqual(midOfTheMonth) || fundTransferDate.isBefore(midOfTheMonth)) {
                   LocalDateTime expectedPaymentDate = startOfMonth.plusMonths(1);
                   LocalDateTime paymentCreationDate = midOfTheMonth.plusDays(1);
                   expectedPaymentSettingMap.put(transactionType, new ExpectedPaymentSetting(paymentCreationDate, expectedPaymentDate, paymentCreationDate, expectedPaymentDate));
               }
               else if((fundTransferDate.isEqual(midOfTheMonth.plusDays(1)) || fundTransferDate.isAfter(midOfTheMonth.plusDays(1))) &&
                       fundTransferDate.isEqual(endOfTheMonth) || fundTransferDate.isBefore(endOfTheMonth)) {
                   LocalDateTime expectedPaymentDate = midOfTheMonth.plusMonths(1).plusDays(1);
                   LocalDateTime paymentCreationDate = endOfTheMonth.plusDays(1);
                   expectedPaymentSettingMap.put(transactionType, new ExpectedPaymentSetting(paymentCreationDate, expectedPaymentDate, paymentCreationDate, expectedPaymentDate));
               }
           }
       }
        System.out.println(expectedPaymentSettingMap);
    }
}
