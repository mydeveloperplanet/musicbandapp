package com.mydeveloperplanet.musicbandapp;

import static com.tngtech.archunit.core.domain.JavaModifier.FINAL;
import static com.tngtech.archunit.core.domain.JavaModifier.PRIVATE;

import java.util.List;
import java.util.logging.Logger;

import com.enofex.taikai.Taikai;
import com.enofex.taikai.core.ClassCriteria;
import com.enofex.taikai.java.ImportPatterns;

import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

class ArchitectureTest {

    private static final String BASE_PACKAGE = ArchitectureTest.class.getPackageName();

    @Test
    void architecture() {
        Taikai.builder()
                .namespace(BASE_PACKAGE)
                .failOnEmpty(true)
                .java(java -> java
                        // Spring Configuration rules
                        .classesShouldResideInPackage(ClassCriteria.nameMatching(".*Config"), BASE_PACKAGE + ".config")
                        .classesShouldNotBeAnnotatedWith(ClassCriteria.annotatedWith(ConfigurationProperties.class), Configuration.class)
                        .classesShouldNotBeAnnotatedWith(ClassCriteria.annotatedWith(ConfigurationProperties.class), EnableConfigurationProperties.class)
                        .classesShouldBeAnnotatedWith(ClassCriteria.type(".*Application"), ConfigurationPropertiesScan.class)
                        .classesShouldBeRecords(ClassCriteria.annotatedWith(ConfigurationProperties.class))
                        // end Spring Configuration rules
                        .noUsageOfDeprecatedAPIs()
                        .noUsageOfSystemOutOrErr()
                        .fieldsShouldNotBePublic()
                        .finalClassesShouldNotHaveProtectedMembers()
                        .methodsShouldNotDeclareGenericExceptions()
                        .utilityClassesShouldBeFinalAndHavePrivateConstructor()
                        .serialVersionUIDFieldsShouldBeStaticFinalLong()
                        .classesShouldImplementHashCodeAndEquals()
                        .imports(imports -> imports
                                .shouldHaveNoCycles()
                                .shouldNotImport(ImportPatterns.shaded()))
                        .naming(naming -> naming
                                .packagesShouldMatchDefault()
                                .classesShouldNotMatch(".*Impl")
                                .constantsShouldFollowConventions()
                                .enumConstantsShouldFollowConventions()
                                .interfacesShouldNotHavePrefixI()))
                .logging(logging -> logging
                        .loggersShouldFollowConventions(Logger.class, "logger", List.of(PRIVATE, FINAL)))
                .test(test -> test
                        .junit(junit -> junit
                                .classesShouldEndWithTest()
                                .classesShouldBePackagePrivate(ClassCriteria.nameMatching(".*Test"))
                                .classesShouldNotBeAnnotatedWithDisabled()
                                .methodsShouldBePackagePrivate()
                                .methodsShouldNotBeAnnotatedWithDisabled()
                                .methodsShouldNotDeclareExceptions()
                                .methodsShouldContainAssertionsOrVerifications()
                                .testsShouldBeExecutable()))
                .spring(spring -> spring
                        .noAutowiredFields()
                        .noInjectionIntoStaticFields()
                        .noSelfInvocationOfProxiedMethods()
                        .boot(boot -> boot
                                .applicationClassShouldResideInPackage(BASE_PACKAGE))
                        .controllers(controllers -> controllers
                                .namesShouldEndWithController()
                                .shouldBeAnnotatedWithRestController()
                                .shouldBePackagePrivate()
                                .shouldNotDependOnOtherControllers()
                                .shouldNotDependOnRepositories())
                        .services(services -> services
                                .namesShouldEndWithService()
                                .shouldBeAnnotatedWithService()
                                .shouldNotDependOnControllers())
                        .repositories(repositories -> repositories
                                .namesShouldEndWithRepository()
                                .shouldBeAnnotatedWithRepository()
                                .shouldNotDependOnServices()
                                .shouldNotDependOnControllers())
                        .transactional(transactional -> transactional
                                .methodsShouldBePublic()
                                .shouldNotBeSelfInvoked()
                                .shouldNotBeUsedInControllers()))
                .build()
                .checkAll();
    }
}
