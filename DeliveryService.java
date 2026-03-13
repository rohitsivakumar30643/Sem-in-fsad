
package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;

public interface DeliveryService {
    Delivery addDelivery(Delivery delivery);
    String deleteDelivery(int id);
}
