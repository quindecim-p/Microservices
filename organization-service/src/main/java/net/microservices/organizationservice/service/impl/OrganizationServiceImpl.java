package net.microservices.organizationservice.service.impl;

import lombok.AllArgsConstructor;
import net.microservices.organizationservice.dto.OrganizationDto;
import net.microservices.organizationservice.entity.Organization;
import net.microservices.organizationservice.exception.ResourceNotFoundException;
import net.microservices.organizationservice.repository.OrganizationRepository;
import net.microservices.organizationservice.service.OrganizationService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {

    private OrganizationRepository organizationRepository;

    private ModelMapper modelMapper;

    @Override
    public OrganizationDto saveOrganization(OrganizationDto organizationDto) {
        Organization organization = modelMapper.map(organizationDto, Organization.class);

        Organization savedOrganization = organizationRepository.save(organization);

        return modelMapper.map(savedOrganization, OrganizationDto.class);
    }

    @Override
    public OrganizationDto getOrganizationByCode(String organizationCode) {
        Organization organization = organizationRepository.findByOrganizationCode(organizationCode).orElseThrow(
                () -> new ResourceNotFoundException("Organization", "organizationCode", organizationCode)
        );

        return modelMapper.map(organization, OrganizationDto.class);
    }

}