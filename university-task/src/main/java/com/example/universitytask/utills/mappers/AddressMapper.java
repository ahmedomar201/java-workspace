package com.example.universitytask.utills.mappers;

import com.example.universitytask.models.dtos.requests.AddressRequest;
import com.example.universitytask.models.entities.Address;
import com.example.universitytask.models.dtos.responses.AddressResponse;

import java.util.Optional;

public final class AddressMapper {
    private AddressMapper() {
        throw new AssertionError("Cannot be instantiated");
    }

    public static Address toAddress(final AddressRequest addressRequest) {
        return Address.builder()
                .country(addressRequest.country())
                .governance(addressRequest.governance())
                .city(addressRequest.city())
                .street(addressRequest.street())
                .buildingNumber(addressRequest.buildingNumber())
                .floorNumber(addressRequest.floor())
                .apartmentNumber(addressRequest.apartmentNumber())
                .build();
    }

    public static Optional<AddressResponse> toAddressResponse(final Address address) {
        if (address == null) {
            return Optional.empty();
        }

        return Optional.of(AddressResponse.builder()
                .country(address.getCountry())
                .governance(address.getGovernance())
                .city(address.getCity())
                .street(address.getStreet())
                .buildingNumber(address.getBuildingNumber())
                .floorNumber(address.getFloorNumber())
                .apartmentNumber(address.getApartmentNumber())
                .build());
    }
}
