package adoption.web;

import adoption.repository.AdoptionApplicationRepository;
import adoption.repository.AdoptionAssessmentRepository;
import adoption.repository.AnimalRepository;
import adoption.repository.UserRepository;
import adoption.service.AdoptionApplicationService;
import adoption.service.AdoptionAssessmentService;
import adoption.service.AnimalService;
import adoption.service.AuthService;
import adoption.service.BrowseService;
import adoption.service.CareGuideService;

/*
 * The same services that Main.java builds for the console app.
 * The website only calls them; it does not repeat any rule.
 */
final class Services {

    final UserRepository users = new UserRepository();
    final AnimalRepository animals = new AnimalRepository();
    final AuthService auth = new AuthService(users);
    final AnimalService animalService = new AnimalService(animals, users);
    final BrowseService browse = new BrowseService(animals, users);
    final AdoptionAssessmentService assessments =
            new AdoptionAssessmentService(new AdoptionAssessmentRepository());
    final AdoptionApplicationService applications =
            new AdoptionApplicationService(
                    new AdoptionApplicationRepository(),
                    assessments,
                    animals,
                    users);
    final CareGuideService guides = new CareGuideService();

    /* The poster of a listing, or null if the account cannot be found (used for the "Posted by" link on cards). */
    adoption.model.User posterOf(adoption.model.Animal animal) {
        try {
            return users.findByID(animal.getPosterID()).orElse(null);
        } catch (adoption.exception.AdoptionException e) {
            return null;
        }
    }
}
