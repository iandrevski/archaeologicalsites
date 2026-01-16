package mk.ukim.finki.wp.jan2025g1.service.impl;

import mk.ukim.finki.wp.jan2025g1.model.SiteLocation;
import mk.ukim.finki.wp.jan2025g1.model.exceptions.InvalidArchaeologicalSiteIdException;
import mk.ukim.finki.wp.jan2025g1.repository.SiteLocationRepository;
import mk.ukim.finki.wp.jan2025g1.service.SiteLocationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SiteLocationServiceImpl implements SiteLocationService {
    private final SiteLocationRepository locationRepository;

    public SiteLocationServiceImpl(SiteLocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @Override
    public SiteLocation findById(Long id) {
        return locationRepository.findById(id).orElseThrow(InvalidArchaeologicalSiteIdException::new);
    }

    @Override
    public List<SiteLocation> listAll() {
        return locationRepository.findAll();
    }

    @Override
    public SiteLocation create(String city, String country) {
        return locationRepository.save(new SiteLocation(city, country));
    }
}
