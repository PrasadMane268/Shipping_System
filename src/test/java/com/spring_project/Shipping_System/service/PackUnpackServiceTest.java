package com.spring_project.Shipping_System.service;

import com.spring_project.Shipping_System.repository.LPN_PACK_DETAILS_Repository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PackUnpackServiceTest {


    @Mock
    private LPN_PACK_DETAILS_Repository lpnPackDetailsRepository;

    @InjectMocks
    private LPN_PACK_DETAILS_SERVICE lpnPackDetailsService;

    @Test
    public void testPackUnpackService()
    {
        //arrange
        when( lpnPackDetailsRepository.generateMasterLPN()).thenReturn("MLPN0000000001");

        //act
        String result= lpnPackDetailsService.createMasterLPN();

        //Assert
        assertEquals("MLPN0000000001", result);

    }


}
