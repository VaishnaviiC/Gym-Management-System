package GymPackage;

import com.Membership.entity.GymPackage;
import com.Membership.exception.ResourceNotFoundException;
import com.Membership.repository.GymPackageRepository;
import com.Membership.service.GymPackageServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GymPackageServiceImplTest {

    @Mock
    private GymPackageRepository gymPackageRepository;

    @InjectMocks
    private GymPackageServiceImpl gymPackageService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreatePackage() {
        GymPackage gymPackage = new GymPackage();
        when(gymPackageRepository.save(gymPackage)).thenReturn(gymPackage);
        assertEquals(gymPackage, gymPackageService.createPackage(gymPackage));
    }

    @Test
    void testGetAllPackages() {
        gymPackageService.getAllPackages();
        verify(gymPackageRepository, times(1)).findAll();
    }

    @Test
    void testGetPackageById_Success() {
        GymPackage gymPackage = new GymPackage();
        when(gymPackageRepository.findById(1L)).thenReturn(Optional.of(gymPackage));
        assertEquals(gymPackage, gymPackageService.getPackageById(1L));
    }

    @Test
    void testGetPackageById_NotFound() {
        when(gymPackageRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> gymPackageService.getPackageById(1L));
    }
}