package org.stepdef;

import java.sql.DriverManager;

import org.baseclass.FunctionalLibrary;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.pom.Blog;
import org.pom.BookNow;
import org.pom.BrowserLaunch;
import org.pom.Cosmetic;
import org.pom.HomePage;
import org.pom.MedicalPage;
import org.pom.Resource;
import org.pom.Shop;
import org.pom.Spa;
import org.pom.Surgical;
import org.pom.VeinClinic;

import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends FunctionalLibrary {

//	Call all classes from POM package
	
	BrowserLaunch b;
	HomePage hp;
	MedicalPage mp;
	Surgical s;
	VeinClinic v;
	Cosmetic c;
	Spa spa;
	Resource r;
	Shop shop;
	BookNow book;
	Blog blog;

//	Call browser launch for launch the browser
	
	@Given("User launch the browser")
	public void user_launch_the_browser() throws Exception {

		b = new BrowserLaunch(driver);
		b.browser();

		b.url();

	}
	
//	Homepage

	@When("User click on meet our team button")
	public void user_click_on_meet_our_team_button() throws Exception {
		hp = new HomePage(driver);
		hp.meetOurTeam();
	}

	@When("User read meet our team paragraph")
	public void user_read_meet_our_team_paragraph() throws Exception {
		hp.readMeetOurTeamPara();
	}

	@When("User click on DIVYA SHOKEEN read more button")
	public void user_click_on_divya_shokeen_read_more_button() throws Exception {
		hp.divyaShokeenReadMoreButton();
	}

	@Then("User read DIVYA SHOKEEN paragraph")
	public void user_read_divya_shokeen_paragraph() throws Exception {
		hp.divyaShokeenParagraph();
	}

	@Then("User come back again meet our team1")
	public void user_come_back_again_meet_our_team1() throws Exception {
		hp.backAgainMeetOurTeam1();
	}

	@Then("User click RAJ KHALSA read more button")
	public void user_click_raj_khalsa_read_more_button() throws Exception {
		hp.rajKhalsaReadMoreButton();
	}

	@Then("User read RAJ KHALSA paragraph")
	public void user_read_raj_khalsa_paragraph() throws Exception {
		hp.rajKhalsaParagraph();
	}

	@Then("User come back again meet our team2")
	public void user_come_back_again_meet_our_team2() throws Exception {
		hp.backAgainMeetOurTeam2();
	}

	@Then("User click NIKKI TANG MD read more button")
	public void user_click_nikki_tang_md_read_more_button() throws Exception {
		hp.nikkiTangMdReadMoreButton();
	}

	@Then("User read NIKKI TANG MD paragraph")
	public void user_read_nikki_tang_md_paragraph() throws Exception {
		hp.nikkiTangMdParagraph();
	}

	@Then("User come back meet our team3")
	public void user_come_back_meet_our_team3() throws Exception {
		hp.backAgainMeetOurTeam3();
	}

	@Then("User click ANH-DAO LE read more button")
	public void user_click_anh_dao_le_read_more_button() throws Exception {
		hp.anhDaoLeReadMoreButton();
	}

	@Then("User read ANH-DAO LE paragraph")
	public void user_read_anh_dao_le_paragraph() throws Exception {
		hp.anhDaoLeParagraph();
	}

	@Then("User come back meet our team4")
	public void user_come_back_meet_our_team4() throws Exception {
		hp.backAgainMeetOurTeam4();
	}

	@Then("User click RITA BALYAN read more button")
	public void user_click_rita_balyan_read_more_button() throws Exception {
		hp.ritaBalyanReadMoreButton();
	}

	@Then("User read RITA BALYAN paragraph")
	public void user_read_rita_balyan_paragraph() throws Exception {
		hp.ritaBalyanParagraph();
	}

	@Then("User come back meet out team5")
	public void user_come_back_meet_out_team5() throws Exception {
		hp.backAgainMeetOurTeam5();
	}

	@Then("User click MELISSA MAURER read more button")
	public void user_click_melissa_maurer_read_more_button() throws Exception {
		hp.melissaMaurerReadMoreButton();
	}

	@Then("User read MELISSA MAURER paragraph")
	public void user_read_melissa_maurer_paragraph() throws Exception {
		hp.melissaMaurerParagraph();
	}

	@Then("User come back meet out team6")
	public void user_come_back_meet_out_team6() throws Exception {
		hp.backAgainMeetOurTeam6();
	}

	@Then("User click ISABEL NGUYEN read more button")
	public void user_click_isabel_nguyen_read_more_button() throws Exception {
		hp.isabelNguyenReadMoreButton();
	}

	@Then("User read ISABEL NGUYEN paragraph")
	public void user_read_isabel_nguyen_paragraph() throws Exception {
		hp.isabelNguyenParagraph();
	}

	@Then("User come back meet out team7")
	public void user_come_back_meet_out_team7() throws Exception {
		hp.backAgainMeetOurTeam7();
	}

	@Then("User click STEFANI CORTRIGHT read more button")
	public void user_click_stefani_cortright_read_more_button() throws Exception {
		hp.stefaniCortrightReadMoreButton();
	}

	@Then("User read STEFANI CORTRIGHT paragraph")
	public void user_read_stefani_cortright_paragraph() throws Exception {
		hp.stefaniCortrightParagraph();
	}

	@Then("User come back meet out team8")
	public void user_come_back_meet_out_team8() throws Exception {
		hp.backAgainMeetOurTeam8();
	}

//	Medical 
	
	@Then("User click Medical button")
	public void user_click_medical_button() throws Exception {

//		b = new BrowserLaunch(driver);
//
//		b.browser();
//
//		b.url();

		mp = new MedicalPage(driver);

		mp.medical();
	}

	@Then("User read medical paragraph")
	public void user_read_medical_paragraph() throws Exception {
		mp.medicalParagraph();
	}

	@Then("User click ACNE button")
	public void user_click_acne_button() throws Exception {
		mp.acneButton();
	}

	@Then("User read ACNE paragraph")
	public void user_read_acne_paragraph() throws Exception {
		mp.acneParagraph();
	}

	@Then("User come back medical page")
	public void user_come_back_medical_page() throws Exception {
		mp.medicalPage();
	}

	@Then("User click ALLERGIES button")
	public void user_click_allergies_button() throws Exception {
		mp.allergiesButton();
	}

	@Then("User read ALLERGIES paragraph")
	public void user_read_allergies_paragraph() throws Exception {
		mp.allergiesParagraph();
	}

	@Then("User come back medical page1")
	public void user_come_back_medical_page1() throws Exception {
		mp.medicalPage1();
	}

	@Then("User click ECZEMA button")
	public void user_click_eczema_button() throws Exception {
		mp.eczemaButton();
	}

	@Then("User read ECZEMA paragraph")
	public void user_read_eczema_paragraph() throws Exception {
		mp.eczemaParagraph();
	}

	@Then("User come back medical page2")
	public void user_come_back_medical_page2() throws Exception {
		mp.medicalPage2();
	}

	@Then("User click MELASMA button")
	public void user_click_melasma_button() throws Exception {
		mp.melasmaButton();
	}

	@Then("User read MELASMA paragraph")
	public void user_read_melasma_paragraph() throws Exception {
		mp.melasmaParagraph();
	}

	@Then("User come back medical page3")
	public void user_come_back_medical_page3() throws Exception {
		mp.medicalPage3();
	}

	@Then("User click RASHES button")
	public void user_click_rashes_button() throws Exception {
		mp.rashesButton();
	}

	@Then("User read RASHES paragraph")
	public void user_read_rashes_paragraph() throws Exception {
		mp.rashesParagraph();
	}

	@Then("User come back medical page4")
	public void user_come_back_medical_page4() throws Exception {
		mp.medicalPage4();
	}

	@Then("User click RHINOPHYMA button")
	public void user_click_rhinophyma_button() throws Exception {
		mp.rhinophymaButton();
	}

	@Then("User read RHINOPHYMA paragraph")
	public void user_read_rhinophyma_paragraph() throws Exception {
		mp.rhinophymaParagraph();
	}

	@Then("User come back medical page5")
	public void user_come_back_medical_page5() throws Exception {
		mp.medicalPage5();
	}

	@Then("User click ROSACEA button")
	public void user_click_rosacea_button() throws Exception {
		mp.rosaceaButton();
	}

	@Then("User read ROSACEA paragraph")
	public void user_read_rosacea_paragraph() throws Exception {
		mp.rosacea_Paragraph();

	}

	@Then("User come back medical page6")
	public void user_come_back_medical_page6() throws Exception {
		mp.medicalPage6();
	}

	@Then("User click SKIN CANCER button")
	public void user_click_skin_cancer_button() throws Exception {
		mp.skinCancerButton();
	}

	@Then("User read SKIN CANCER paragraph")
	public void user_read_skin_cancer_paragraph() throws Exception {
		mp.skinCancerParagraph();

	}

	@Then("User come back medical page7")
	public void user_come_back_medical_page7() throws Exception {
		mp.backMedicalPage7();

	}

	@Then("User click SKIN GROWTH button")
	public void user_click_skin_growth_button() throws Exception {
		mp.skinGrowthButton();

	}

	@Then("User read SKIN GROWTH paragraph")
	public void user_read_skin_growth_paragraph() throws Exception {
		mp.skinCancerParagraph();

	}

	@Then("User click Skin Tags button")
	public void user_click_skin_tags_button() throws Exception {
		mp.skinTagsButton();

	}

	@Then("User read Skin Tags paragraph")
	public void user_read_skin_tags_paragraph() throws Exception {
		mp.skinTagsParagraph();

	}

	@Then("User come back skin growth page")
	public void user_come_back_skin_growth_page() throws Exception {
		mp.skinGrowthPage();

	}

	@Then("User click ANGIOMAS button")
	public void user_click_angiomas_button() throws Exception {
		mp.angiomasButton();

	}

	@Then("User read ANGIOMAS paragraph and back to skin growth page")
	public void user_read_angiomas_paragraph_and_back_to_skin_growth_page() throws Exception {
		mp.angiomasParagraph();

	}

	@Then("User click CYSTS button")
	public void user_click_cysts_button() throws Exception {
		mp.CystsButton();

	}

	@Then("User read CYSTS paragraph and back to skin growth page")
	public void user_read_cysts_paragraph_and_back_to_skin_growth_page() throws Exception {
		mp.CystsParagraph();

	}

	@Then("User click Fatty Tumors \\/ Lipomas button")
	public void user_click_fatty_tumors_lipomas_button() throws Exception {
		mp.fattyTumorsLipomasButton();

	}

	@Then("User read Fatty Tumors \\/ Lipomas paragraph and back to skin growth page")
	public void user_read_fatty_tumors_lipomas_paragraph_and_back_to_skin_growth_page() throws Exception {
		mp.fattyTumorsLipomasParagraph();

	}

	@Then("User click Moles button")
	public void user_click_moles_button() throws Exception {
		mp.molesButton();

	}

	@Then("User read Moles paragraph and come back to skin growth page")
	public void user_read_moles_paragraph_and_come_back_to_skin_growth_page() throws Exception {
		mp.molesParagraph();

	}

	@Then("User click Keloids button")
	public void user_click_keloids_button() throws Exception {
		mp.keloidsButton();

	}

	@Then("User read Keloids paragraph and come back to skin growth page")
	public void user_read_keloids_paragraph_and_come_back_to_skin_growth_page() throws Exception {
		mp.keloidsParagraph();

	}

	@Then("User click Seborrheic Keratosis button")
	public void user_click_seborrheic_keratosis_button() throws Exception {
		mp.seborrheicKeratosisButton();

	}

	@Then("User read Seborrheic Keratosis paragraph and come back to skin growth page")
	public void user_read_seborrheic_keratosis_paragraph_and_come_back_to_skin_growth_page() throws Exception {
		mp.seborrheicKeratosisParagraph();

	}

	@Then("User click SKIN INFECTIONS button")
	public void user_click_skin_infections_button() throws Exception {
		mp.skinInfectionsButton();
	}

	@Then("User read SKIN INFECTIONS paragraph and come back medical page")
	public void user_read_skin_infections_paragraph_and_come_back_medical_page() throws Exception {
		mp.skinInfectionsParagraph();
	}

	@Then("User click PSORIASIS button")
	public void user_click_psoriasis_button() throws Exception {
		mp.psoriasisButton();
	}

	@Then("User read PSORIASIS paragraph and come back medical page")
	public void user_read_psoriasis_paragraph_and_come_back_medical_page() throws Exception {
		mp.psoriasisParagraph();
	}

	@Then("User click PEDIATRIC DERMATOLOGY button")
	public void user_click_pediatric_dermatology_button() throws Exception {
		mp.pediatricDermatologyButton();
	}

	@Then("User read PEDIATRIC DERMATOLOGY paragraph and come back medical page")
	public void user_read_pediatric_dermatology_paragraph_and_come_back_medical_page() throws Exception {
		mp.pediatricDermatologyParagraph();
	}

//	Surgical 
	
	@Then("User click surgical page")
	public void user_click_surgical_page() throws Exception {

//		b = new BrowserLaunch(driver);
//
//		b.browser();
//
//		b.url();

		s = new Surgical(driver);

		s.surgicalPage();

	}

	@Then("User read surgical paragraph and come back to surgical page")
	public void user_read_surgical_paragraph_and_come_back_to_surgical_page() throws Exception {

		s.surgicalParagraph();
	}

	@Then("User click TYPES OF SKIN CANCER button")
	public void user_click_types_of_skin_cancer_button() throws Exception {
		s.typesOfSkinCancerButton();

	}

	@Then("User read skin cancer paragraph and come back to surgical page")
	public void user_read_skin_cancer_paragraph_and_come_back_to_surgical_page() throws Exception {
		s.skinCancerParagraph();
	}

	@Then("User click EXCISIONS button")
	public void user_click_excisions_button() throws Exception {
		s.excisionsButton();

	}

	@Then("User read EXCISIONS paragraph and come back to surgical page")
	public void user_read_excisions_paragraph_and_come_back_to_surgical_page() throws Exception {
		s.excisionsParagraph();
	}

	@Then("User click MOHS SURGERY button")
	public void user_click_mohs_surgery_button() throws Exception {
		s.mohsSurgeryButton();
	}

	@Then("User read MOHS SURGERY paragraph and come back to surgical page")
	public void user_read_mohs_surgery_paragraph_and_come_back_to_surgical_page() throws Exception {
		s.mohsSurgeryParagraph();
	}

	@Then("User click SUPERFICIAL RADIATION SURGERY button")
	public void user_click_superficial_radiation_surgery_button() throws Exception {
		s.superficialRadiationSurgeryButton();
	}

	@Then("User read SUPERFICIAL RADIATION SURGERY paragraph")
	public void user_read_superficial_radiation_surgery_paragraph() throws Exception {
		s.superficialRadiationSurgeryParagraph();

	}
	
//	Vein clinic

	@When("User click Vein Clinic button")
	public void user_click_vein_clinic_button() throws Exception {

//		b = new BrowserLaunch(driver);
//
//		b.browser();
//
//		b.url();

		v = new VeinClinic(driver);

		v.veinClinicPage();

	}

	@Then("User read about Vein Clinic and read treatments details")
	public void user_read_about_vein_clinic_and_read_treatments_details() throws Exception {

		v.veinClinicParagraph();
	}
	
//	Cosmetic 

	@When("User click Cosmetic button")
	public void user_click_cosmetic_button() throws Exception {

//		b = new BrowserLaunch(driver);
//
//		b.browser();
//
//		b.url();

		c = new Cosmetic(driver);

		c.cosmeticButton();

	}

	@Then("User click ACNE COSMETIC button")
	public void user_click_acne_cosmetic_button() throws Exception {
		c.acneCosmeticButton();

	}

	@Then("User read ACNE paragraph and come back to cosmetic page")
	public void user_read_acne_paragraph_and_come_back_to_cosmetic_page() throws Exception {

		c.acneParagraph();
	}

	@Then("User click ACNE SCARS button")
	public void user_click_acne_scars_button() throws Exception {
		c.acneScarsButton();

	}

	@Then("User read ACNE SCARS paragraph and come back to cosmetic page")
	public void user_read_acne_scars_paragraph_and_come_back_to_cosmetic_page() throws Exception {
		c.acneScarsParagraph();

	}

	@Then("User click AGING HANDS button")
	public void user_click_aging_hands_button() throws Exception {
		c.agingHandsButton();

	}

	@Then("User read AGING HANDS paragraph and come back to cosmetic page")
	public void user_read_aging_hands_paragraph_and_come_back_to_cosmetic_page() throws Exception {
		c.agingHandsParagraph();

	}

	@Then("User click CELLULITE button")
	public void user_click_cellulite_button() throws Exception {
		c.celluliteButton();

	}

	@Then("User read CELLULITE paragraph and come back to cosmetic page")
	public void user_read_cellulite_paragraph_and_come_back_to_cosmetic_page() throws Exception {
		c.celluliteParagraph();

	}

	@Then("User click DARK CIRCLES button")
	public void user_click_dark_circles_button() throws Exception {
		c.darkCirclesButton();

	}

	@Then("User read DARK CIRCLES paragraph and come back to cosmetic page")
	public void user_read_dark_circles_paragraph_and_come_back_to_cosmetic_page() throws Exception {
		c.darkCirclesParagraph();

	}

	@Then("User click HAIR LOSS button")
	public void user_click_hair_loss_button() throws Exception {
		c.hairLossButton();

	}

	@Then("User read HAIR LOSS paragraph and come back to cosmetic page")
	public void user_read_hair_loss_paragraph_and_come_back_to_cosmetic_page() throws Exception {
		c.hairLossParagraph();

	}

	@Then("User click LIPS button")
	public void user_click_lips_button() throws Exception {
		c.lipsButton();

	}

	@Then("User read LIPS paragraph and come back to cosmetic page")
	public void user_read_lips_paragraph_and_come_back_to_cosmetic_page() throws Exception {
		c.lipsParagraph();

	}

	@Then("User click NECK SCULPT button")
	public void user_click_neck_sculpt_button() throws Exception {
		c.neckSculptButton();

	}

	@Then("User read NECK SCULPT paragraph and come back to cosmetic page")
	public void user_read_neck_sculpt_paragraph_and_come_back_to_cosmetic_page() throws Exception {
		c.neckSculptParagraph();

	}

	@Then("User click PORE SIZE button")
	public void user_click_pore_size_button() throws Exception {
		c.poreSizeButton();

	}

	@Then("User read PORE SIZE paragraph and come back to cosmetic page")
	public void user_read_pore_size_paragraph_and_come_back_to_cosmetic_page() throws Exception {
		c.poreSizeParagraph();

	}

	@Then("User click SKIN TAGS in cosmetic button")
	public void user_click_skin_tags_in_cosmetic_button() throws Exception {
		c.skinTagsinCosmeticButton();

	}

	@Then("User read SKIN TAGS paragraph and come back to cosmetic page")
	public void user_read_skin_tags_paragraph_and_come_back_to_cosmetic_page() throws Exception {
		c.skinTagsParagraph();

	}

	@Then("User click UNEVEN TONE button")
	public void user_click_uneven_tone_button() throws Exception {
		c.unevenToneButton();

	}

	@Then("User read UNEVEN TONE paragraph and come back to cosmetic page")
	public void user_read_uneven_tone_paragraph_and_come_back_to_cosmetic_page() throws Exception {
		c.unevenToneParagraph();

	}

	@Then("User click VOLUME LOSS button")
	public void user_click_volume_loss_button() throws Exception {
		c.volumeLossButton();

	}

	@Then("User read VOLUME LOSS paragraph and come back to cosmetic page")
	public void user_read_volume_loss_paragraph_and_come_back_to_cosmetic_page() throws Exception {
		c.volumeLossParagraph();

	}

	@Then("User click WRINKLES button")
	public void user_click_wrinkles_button() throws Exception {
		c.wrinklesButton();

	}

	@Then("User read WRINKLES paragraph and come back to cosmetic page")
	public void user_read_wrinkles_paragraph_and_come_back_to_cosmetic_page() throws Exception {
		c.wrinklesParagraph();

	}

	@Then("User read Cosmetics our services paragraph")
	public void user_read_cosmetics_our_services_paragraph() throws Exception {
		c.cosmeticsOurServicesParagraph();

	}
	
//	SPA

	@Then("User click SPA button")
	public void user_click_spa_button() throws Exception {

//		b = new BrowserLaunch(driver);
//
//		b.browser();
//
//		b.url();

		spa = new Spa(driver);

		spa.SpaButton();
	}

	@Then("User read spa paragraph")
	public void user_read_spa_paragraph() throws Exception {
		spa.SpaContent();

	}

	@Then("User click ACNE spa button")
	public void user_click_acne_spa_button() throws Exception {
		spa.acneSpaButton();

	}

	@Then("User read acne content and back to spa page")
	public void user_read_acne_content_and_back_to_spa_page() throws Exception {
		spa.acneContent();

	}

	@Then("User click Rejuvenating \\/ Anti-Aging button")
	public void user_click_rejuvenating_anti_aging_button() throws Exception {
		spa.rejuvenatingAntiAgingButton();

	}

	@Then("User read Rejuvenating \\/ Anti-Aging content and back to spa page")
	public void user_read_rejuvenating_anti_aging_content_and_back_to_spa_page() throws Exception {
		spa.rejuvenatingAntiAgingContent();

	}

	@Then("User click Rosacea spa button")
	public void user_click_rosacea_spa_button() throws Exception {
		spa.rosaceaSpaButton();

	}

	@Then("User read Rosacea content and back to spa page")
	public void user_read_rosacea_content_and_back_to_spa_page() throws Exception {
		spa.rosaceaContent();

	}

	@Then("User click Classic Skincare spa button")
	public void user_click_classic_skincare_spa_button() throws Exception {
		spa.classicSkincareSpaButton();

	}

	@Then("User read Classic Skincare content")
	public void user_read_classic_skincare_content() throws Exception {
		spa.ClassicSkincareContent();

	}
	
//	Resource

	@Then("User click Resource button")
	public void user_click_resource_button() throws Exception {

//		b = new BrowserLaunch(driver);
//
//		b.browser();
//
//		b.url();

		r = new Resource(driver);

		r.resourceButton();

	}

	@Then("User read all content in resource page")
	public void user_read_all_content_in_resource_page() throws Exception {

		r.resourcePageContent();

	}

	@Then("User click Pre and Post Procedure Care Information button")
	public void user_click_pre_and_post_procedure_care_information_button() throws Exception {

		r.preandPostProcedureCareInformationButton();
	}
	
//	Product testing 

	@Given("User click shop button")
	public void user_click_shop_button() throws Exception {
		shop = new Shop(driver);

		shop.shopButton();
	}

	@When("User click Rosacea product button")
	public void user_click_rosacea_product_button() throws Exception {

		shop.rosaceaProductButton();

	}

	@When("User click ALASTIN MINERAL BRUSH button")
	public void user_click_alastin_mineral_brush_button() throws Exception {

		shop.alastinMineralBrushButton();

	}

	@Then("User click add quantity of the product button")
	public void user_click_add_quantity_of_the_product_button() throws Exception {

		shop.addQuantityOfTheProductButton();

	}

	@Then("User click add to cart button")
	public void user_click_add_to_cart_button() throws Exception {

		shop.addToCartButton();

	}

	@Then("User click less the quantity of the product button")
	public void user_click_less_the_quantity_of_the_product_button() throws Exception {

		shop.lessTheQuantityOfTheProductButton();

	}

	@Then("User click update cart button")
	public void user_click_update_cart_button() throws Exception {

		shop.updateCartButton();

	}

	@Then("User click Proceed to checkout button")
	public void user_click_proceed_to_checkout_button() throws Exception {

		shop.proceedToCheckoutButton();

	}

	@Then("User enter Billing details")
	public void user_enter_billing_details() throws Exception {
		shop.billingDetails();

	}

	@Then("User click place order button")
	public void user_click_place_order_button() throws Exception {
		shop.placeOrderButton();

	}

	@Then("User get order number and order details")
	public void user_get_order_number_and_order_details() throws Exception {
		shop.orderNumberandOrderDetails();

	}

	@Given("User click Rosacea Biotherapy product button")
	public void user_click_rosacea_biotherapy_product_button() throws Exception {

		shop = new Shop(driver);

		shop.rosaceaBiotherapyProduct();

	}

	@When("User click Biotherapy button")
	public void user_click_biotherapy_button() throws Exception {
		shop.biotherapy();

	}

	@When("User click Biotherapy product add to cart button")
	public void user_click_biotherapy_product_add_to_cart_button() throws Exception {
		shop.biotherapyProductAddToCart();

	}

	@Then("User click Biotherapy product Proceed to checkout button")
	public void user_click_biotherapy_product_proceed_to_checkout_button() throws Exception {
		shop.biotherapyProductProceedToCheckout();

	}

	@Then("User enter Biotherapy product Billing details")
	public void user_enter_biotherapy_product_billing_details() throws Exception {
		shop.biotherapyProductBillingDetails();

	}

	@Then("User click Biotherapy product place order button")
	public void user_click_biotherapy_product_place_order_button() throws Exception {

		shop.biotherapyProductPlaceOrder();
	}

	@Then("User get order number and order details of Biotherapy product")
	public void user_get_order_number_and_order_details_of_biotherapy_product() throws Exception {
		shop.getOrderNumberandOrderDetails();

	}

	@Given("User click Acne-Prone button")
	public void user_click_acne_prone_button() throws Exception {

		shop = new Shop(driver);

		shop.acneProneButton();

	}

	@When("User click Elta MD- UV Tinted Broad-Spectrum SPF  product button")
	public void user_click_elta_md_uv_tinted_broad_spectrum_spf_product_button() throws Exception {

		shop.eltaMdUvTintedBroadSpectrumSpfProductButton();

	}

	@Then("User click Elta MD- UV Tinted Broad-Spectrum SPF product add to cart button")
	public void user_click_elta_md_uv_tinted_broad_spectrum_spf_product_add_to_cart_button() throws Exception {
		shop.eltaMdUvTintedBroadSpectrumSpfProductAddToCartButton();

	}

	@Then("User click Elta MD- UV Tinted Broad-Spectrum SPF product Proceed to checkout button")
	public void user_click_elta_md_uv_tinted_broad_spectrum_spf_product_proceed_to_checkout_button() throws Exception {

		shop.eltaMdUvTintedBroadSpectrumSpfProductProceedToCheckoutButton();

	}

	@Then("User enter Elta MD- UV Tinted Broad-Spectrum SPF product Billing details")
	public void user_enter_elta_md_uv_tinted_broad_spectrum_spf_product_billing_details() throws Exception {

		shop.eltaMdUvTintedBroadSpectrumSpfProductBillingDetails();

	}

	@Then("User click Elta MD- UV Tinted Broad-Spectrum SPF product place order button")
	public void user_click_elta_md_uv_tinted_broad_spectrum_spf_product_place_order_button() throws Exception {

		shop.eltaMdUvTintedBroadSpectrumSpfProductPlaceOrderButton();

	}

	@Then("User get order number and order details of Elta MD- UV Tinted Broad-Spectrum SPF product")
	public void user_get_order_number_and_order_details_of_elta_md_uv_tinted_broad_spectrum_spf_product()
			throws Exception {

		shop.orderNumberAndOrderDetailsOfEltaMdUvTintedBroadSpectrumSpfProduct();

	}

	@Given("User click Acne-Prone module button")
	public void user_click_acne_prone_module_button() throws Exception {

		shop = new Shop(driver);

		shop.acneProneModuleButton();

	}

	@When("User click Retinoath product button")
	public void user_click_retinoath_product_button() throws Exception {
		shop.retinoathProductButton();

	}

	@Then("User click Retinoath product add to cart button")
	public void user_click_retinoath_product_add_to_cart_button() throws Exception {

		shop.retinoathProductAddToCartButton();

	}

	@Then("User click Retinoath product Proceed to checkout button")
	public void user_click_retinoath_product_proceed_to_checkout_button() throws Exception {

		shop.retinoathProductProceedToCheckoutButton();

	}

	@Then("User enter Retinoath product Billing details")
	public void user_enter_retinoath_product_billing_details() throws Exception {

		shop.retinoathProductBillingDetails();

	}

	@Then("User click Retinoath product place order button")
	public void user_click_retinoath_product_place_order_button() throws Exception {
		shop.retinoathProductPlaceOrderButton();

	}

	@Then("User get order number and order details of Retinoath product")
	public void user_get_order_number_and_order_details_of_retinoath_product() throws Exception {

		shop.orderNumberandOrderDetailsOfRetinoathProduct();
	}

	@Given("User click The Men Set button")
	public void user_click_the_men_set_button() throws Exception {

		shop = new Shop(driver);

		shop.theMenSetButton();

	}

	@When("User click Post Shave Cooling HydroGel product button")
	public void user_click_post_shave_cooling_hydro_gel_product_button() throws Exception {

		shop.postShaveCoolingHydroGelProductButton();

	}

	@Then("User click Post Shave Cooling HydroGel add to cart button")
	public void user_click_post_shave_cooling_hydro_gel_add_to_cart_button() throws Exception {

		shop.postShaveCoolingHydroGelAddToCartButton();
	}

	@Then("User click Post Shave Cooling HydroGel Proceed to checkout button")
	public void user_click_post_shave_cooling_hydro_gel_proceed_to_checkout_button() throws Exception {

		shop.postShaveCoolingHydroGelProceedToCheckoutButton();

	}

	@Then("User enter Post Shave Cooling HydroGel Billing details")
	public void user_enter_post_shave_cooling_hydro_gel_billing_details() throws Exception {

		shop.postShaveCoolingHydroGelBillingDetails();
	}

	@Then("User click Post Shave Cooling HydroGel place order button")
	public void user_click_post_shave_cooling_hydro_gel_place_order_button() throws Exception {

		shop.postShaveCoolingHydroGelPlaceOrderButton();

	}

	@Then("User get Post Shave Cooling HydroGel order number and order details")
	public void user_get_post_shave_cooling_hydro_gel_order_number_and_order_details() throws Exception {

		shop.postShaveCoolingHydroGelOrderNumberAndOrderDetails();

	}

	@Given("User click The Teen Age Set button")
	public void user_click_the_teen_age_set_button() throws Exception {

		shop = new Shop(driver);

		shop.theTeenAgeSetButton();

	}

	@Given("User click Inzincable product button")
	public void user_click_inzincable_product_button() throws Exception {

		shop.inzincableProductButton();

	}

	@Then("User click Inzincable product add to cart button")
	public void user_click_inzincable_product_add_to_cart_button() throws Exception {

		shop.inzincableProductAddToCartButton();

	}

	@Then("User click Inzincable product Proceed to checkout button")
	public void user_click_inzincable_product_proceed_to_checkout_button() throws Exception {

		shop.inzincableProductProceedToCheckoutButton();

	}

	@Then("User enter Inzincable product Billing details")
	public void user_enter_inzincable_product_billing_details() throws Exception {

		shop.inzincableProductBillingDetails();

	}

	@Then("User click Inzincable product place order button")
	public void user_click_inzincable_product_place_order_button() throws Exception {

		shop.inzincableProductPlaceOrderButton();

	}

	@Then("User get Inzincable product order number and order details")
	public void user_get_inzincable_product_order_number_and_order_details() throws Exception {

		shop.inzincableProductOrderNumberAndOrderDetails();

	}

	@Given("User click The MOM to Be Set button")
	public void user_click_the_mom_to_be_set_button() throws Exception {

		shop = new Shop(driver);

		shop.theMomToBeSetButton();

	}

	@Given("User click TBH Facial Serum product button")
	public void user_click_tbh_facial_serum_product_button() throws Exception {

		shop.tbhFacialSerumProductButton();
	}

	@Then("User click TBH Facial Serum product add to cart button")
	public void user_click_tbh_facial_serum_product_add_to_cart_button() throws Exception {
		shop.tbhFacialSerumProductAddToCartButton();

	}

	@Then("User click TBH Facial Serum product Proceed to checkout button")
	public void user_click_tbh_facial_serum_product_proceed_to_checkout_button() throws Exception {
		shop.tbhFacialSerumProductProceedToCheckoutButton();

	}

	@Then("User enter TBH Facial Serum product Billing details")
	public void user_enter_tbh_facial_serum_product_billing_details() throws Exception {
		shop.tbhFacialSerumProductBillingDetails();

	}

	@Then("User click TBH Facial Serum product place order button")
	public void user_click_tbh_facial_serum_product_place_order_button() throws Exception {

		shop.tbhFacialSerumProductPlaceOrderButton();

	}

	@Then("User get TBH Facial Serum product order number and order details")
	public void user_get_tbh_facial_serum_product_order_number_and_order_details() throws Exception {

		shop.tbhFacialSerumProductOrderNumberAndOrderDetails();

	}

	@Given("User click The MOM to Be  button")
	public void user_click_the_mom_to_be_button() throws Exception {

		shop = new Shop(driver);

		shop.theMomToBeButton();

	}

	@Given("User click Brightening Vitamin C product button")
	public void user_click_brightening_vitamin_c_product_button() throws Exception {

		shop.brighteningVitaminCProductButton();

	}

	@Then("User click Brightening Vitamin C product add to cart button")
	public void user_click_brightening_vitamin_c_product_add_to_cart_button() throws Exception {

		shop.brighteningVitaminCProductAddToCartButton();

	}

	@Then("User click Brightening Vitamin C product Proceed to checkout button")
	public void user_click_brightening_vitamin_c_product_proceed_to_checkout_button() throws Exception {

		shop.brighteningVitaminCProductProceedToCheckoutButton();

	}

	@Then("User enter Brightening Vitamin C product Billing details")
	public void user_enter_brightening_vitamin_c_product_billing_details() throws Exception {

		shop.brighteningVitaminCProductBillingDetails();

	}

	@Then("User click Brightening Vitamin C product place order button")
	public void user_click_brightening_vitamin_c_product_place_order_button() throws Exception {

		shop.brighteningVitaminCProductPlaceOrderButton();

	}

	@Then("User get Brightening Vitamin C product order number and order details")
	public void user_get_brightening_vitamin_c_product_order_number_and_order_details() throws Exception {

		shop.brighteningVitaminCProductOrderNumberAndOrderDetails();

	}

	@Given("User click The MOM To Be Set product button")
	public void user_click_the_mom_to_be_set_product_button() throws Exception {

		shop = new Shop(driver);

		shop.theMomToBeSetProductButton();

	}

	@Given("User click Hydrating Eye Cream product button")
	public void user_click_hydrating_eye_cream_product_button() throws Exception {

		shop.hydratingEyeCreamProductButton();

	}

	@Then("User click Hydrating Eye Cream product add to cart button")
	public void user_click_hydrating_eye_cream_product_add_to_cart_button() throws Exception {

		shop.hydratingEyeCreamProductAddToCartButton();

	}

	@Then("User click Hydrating Eye Cream product Proceed to checkout button")
	public void user_click_hydrating_eye_cream_product_proceed_to_checkout_button() throws Exception {

		shop.hydratingEyeCreamProductProceedToCheckoutButton();

	}

	@Then("User enter Hydrating Eye Cream product Billing details")
	public void user_enter_hydrating_eye_cream_product_billing_details() throws Exception {

		shop.hydratingEyeCreamProductBillingDetails();

	}

	@Then("User click Hydrating Eye Cream product place order button")
	public void user_click_hydrating_eye_cream_product_place_order_button() throws Exception {

		shop.hydratingEyeCreamProductPlaceOrderButton();

	}

	@Then("User get Hydrating Eye Cream product order number and order details")
	public void user_get_hydrating_eye_cream_product_order_number_and_order_details() throws Exception {

		shop.hydratingEyeCreamProductOrderNumberAndOrderDetails();

	}

	@Given("User click The Ocean Skin Set button")
	public void user_click_the_ocean_skin_set_button() throws Exception {

		shop = new Shop(driver);

		shop.theOceanSkinSetButton();

	}

	@Given("User click Hydrating Face Mask product button")
	public void user_click_hydrating_face_mask_product_button() throws Exception {

		shop.hydratingFaceMaskProductButton();

	}

	@Then("User click Hydrating Face Mask product add to cart button")
	public void user_click_hydrating_face_mask_product_add_to_cart_button() throws Exception {

		shop.hydratingFaceMaskProductAddToCartButton();

	}

	@Then("User click Hydrating Face Mask product Proceed to checkout button")
	public void user_click_hydrating_face_mask_product_proceed_to_checkout_button() throws Exception {

		shop.hydratingFaceMaskProductProceedToCheckoutButton();

	}

	@Then("User enter Hydrating Face Mask product Billing details")
	public void user_enter_hydrating_face_mask_product_billing_details() throws Exception {

		shop.hydratingFaceMaskProductBillingDetails();

	}

	@Then("User click Hydrating Face Mask product place order button")
	public void user_click_hydrating_face_mask_product_place_order_button() throws Exception {

		shop.hydratingFaceMaskProductPlaceOrderButton();

	}

	@Then("User get Hydrating Face Mask product order number and order details")
	public void user_get_hydrating_face_mask_product_order_number_and_order_details() throws Exception {

		shop.hydratingFaceMaskProductOrderNumberAndOrderDetails();

	}

	@Given("User click The Ocean Skin set product button")
	public void user_click_the_ocean_skin_set_product_button() throws Exception {

		shop = new Shop(driver);

		shop.theOceanSkinSetProductButton();

	}

	@Given("User click Ocean Mist product button")
	public void user_click_ocean_mist_product_button() throws Exception {

		shop.oceanMistProductButton();

	}

	@Then("User click Ocean Mist product add to cart button")
	public void user_click_ocean_mist_product_add_to_cart_button() throws Exception {

		shop.oceanMistProductAddToCartButton();

	}

	@Then("User click Ocean Mist product Proceed to checkout button")
	public void user_click_ocean_mist_product_proceed_to_checkout_button() throws Exception {

		shop.oceanMistProductProceedToCheckoutButton();

	}

	@Then("User enter Ocean Mist product Billing details")
	public void user_enter_ocean_mist_product_billing_details() throws Exception {

		shop.oceanMistProductBillingDetails();

	}

	@Then("User click Ocean Mist product place order button")
	public void user_click_ocean_mist_product_place_order_button() throws Exception {

		shop.oceanMistProductPlaceOrderButton();

	}

	@Then("User get Ocean Mist product order number and order details")
	public void user_get_ocean_mist_product_order_number_and_order_details() throws Exception {

		shop.oceanMistProductOrderNumberAndOrderDetails();

	}

	@Given("User click Daily Moisturizer product button")
	public void user_click_daily_moisturizer_product_button() throws Exception {

		shop = new Shop(driver);

		shop.dailyMoisturizerProductButton();

	}

	@Given("User click Daily Moisturizer product add to cart button")
	public void user_click_daily_moisturizer_product_add_to_cart_button() throws Exception {

		shop.dailyMoisturizerProductAddToCartButton();

	}

	@Then("User click Daily Moisturizer product Proceed to checkout button")
	public void user_click_daily_moisturizer_product_proceed_to_checkout_button() throws Exception {

		shop.dailyMoisturizerProductProceedToCheckoutButton();

	}

	@Then("User enter Daily Moisturizer product Billing details")
	public void user_enter_daily_moisturizer_product_billing_details() throws Exception {

		shop.DailyMoisturizerProductBillingDetails();

	}

	@Then("User click Daily Moisturizer product place order button")
	public void user_click_daily_moisturizer_product_place_order_button() throws Exception {

		shop.dailyMoisturizerProductPlaceOrderButton();

	}

	@Then("User get Daily Moisturizer product order number and order details")
	public void user_get_daily_moisturizer_product_order_number_and_order_details() throws Exception {

		shop.dailyMoisturizerProductOrderNumberAndOrderDetails();

	}

	@Given("User click Pigment Corrector product button")
	public void user_click_pigment_corrector_product_button() throws Exception {

		shop = new Shop(driver);

		shop.pigmentCorrectorProductButton();

	}

	@Given("User click Pigment Corrector product add to cart button")
	public void user_click_pigment_corrector_product_add_to_cart_button() throws Exception {

		shop.pigmentCorrectorProductAddToCartButton();

	}

	@Then("User click Pigment Corrector product Proceed to checkout button")
	public void user_click_pigment_corrector_product_proceed_to_checkout_button() throws Exception {

		shop.pigmentCorrectorProductProceedToCheckoutButton();

	}

	@Then("User enter Pigment Corrector product Billing details")
	public void user_enter_pigment_corrector_product_billing_details() throws Exception {

		shop.PigmentCorrectorProductBillingDetails();

	}

	@Then("User click Pigment Corrector product place order button")
	public void user_click_pigment_corrector_product_place_order_button() throws Exception {

		shop.pigmentCorrectorProductPlaceOrderButton();

	}

	@Then("User get Pigment Corrector product order number and order details")
	public void user_get_pigment_corrector_product_order_number_and_order_details() throws Exception {

		shop.pigmentCorrectorProductOrderNumberAndOrderDetails();

	}

	@Given("User click Facial Cleanser product button")
	public void user_click_facial_cleanser_product_button() throws Exception {

		shop = new Shop(driver);

		shop.facialCleanserProductButton();

	}

	@Given("User click Facial Cleanser product add to cart button")
	public void user_click_facial_cleanser_product_add_to_cart_button() throws Exception {

		shop.facialCleanserProductAddToCartButton();

	}

	@Then("User click Facial Cleanser product Proceed to checkout button")
	public void user_click_facial_cleanser_product_proceed_to_checkout_button() throws Exception {

		shop.facialCleanserProductProceedToCheckoutButton();

	}

	@Then("User enter Facial Cleanser product Billing details")
	public void user_enter_facial_cleanser_product_billing_details() throws Exception {

		shop.FacialCleanserProductBillingDetails();

	}

	@Then("User click Facial Cleanser product place order button")
	public void user_click_facial_cleanser_product_place_order_button() throws Exception {

		shop.facialCleanserProductPlaceOrderButton();

	}

	@Then("User get Facial Cleanser product order number and order details")
	public void user_get_facial_cleanser_product_order_number_and_order_details() throws Exception {

		shop.facialCleanserProductOrderNumberAndOrderDetails();

	}

	@Given("User click Retexurizing Pads product button")
	public void user_click_retexurizing_pads_product_button() throws Exception {

		shop = new Shop(driver);

		shop.retexurizingPadsProductButton();

	}

	@Given("User click Retexurizing Pads product add to cart button")
	public void user_click_retexurizing_pads_product_add_to_cart_button() throws Exception {

		shop.retexurizingPadsProductAddToCartButton();

	}

	@Then("User click Retexurizing Pads product Proceed to checkout button")
	public void user_click_retexurizing_pads_product_proceed_to_checkout_button() throws Exception {

		shop.retexurizingPadsProductProceedToCheckoutButton();

	}

	@Then("User enter Retexurizing Pads product Billing details")
	public void user_enter_retexurizing_pads_product_billing_details() throws Exception {

		shop.retexurizingPadsProductBillingDetails();

	}

	@Then("User click Retexurizing Pads product place order button")
	public void user_click_retexurizing_pads_product_place_order_button() throws Exception {

		shop.retexurizingPadsProductPlaceOrderButton();

	}

	@Then("User get Retexurizing Pads product order number and order details")
	public void user_get_retexurizing_pads_product_order_number_and_order_details() throws Exception {

		shop.retexurizingPadsProductOrderNumberAndOrderDetails();

	}

	@Given("User click Skin Drops Bronze Sand product button")
	public void user_click_skin_drops_bronze_sand_product_button() throws Exception {

		shop = new Shop(driver);

		shop.skinDropsISDINBronzeProductButton();
	}

	@Given("User click Skin Drops Bronze Sand product add to cart button")
	public void user_click_skin_drops_bronze_sand_product_add_to_cart_button() throws Exception {

		shop.skinDropsISDINBronzeProductAddToCartButton();

	}

	@Then("User click Skin Drops Bronze Sand product Proceed to checkout button")
	public void user_click_skin_drops_bronze_sand_product_proceed_to_checkout_button() throws Exception {

		shop.skinDropsISDINBronzeProductProceedToCheckoutButton();

	}

	@Then("User enter Skin Drops Bronze Sand product Billing details")
	public void user_enter_skin_drops_bronze_sand_product_billing_details() throws Exception {

		shop.skinDropsISDINBronzeProductBillingDetails();

	}

	@Then("User click Skin Drops Bronze Sand product place order button")
	public void user_click_skin_drops_bronze_sand_product_place_order_button() throws Exception {

		shop.skinDropsISDINBronzeProductPlaceOrderButton();

	}

	@Then("User get Skin Drops Bronze Sand product order number and order details")
	public void user_get_skin_drops_bronze_sand_product_order_number_and_order_details() throws Exception {

		shop.skinDropsISDINBronzeProductOrderNumberAndOrderDetails();

	}

	@Given("User click THREE IN ONE CONTOURING ROLLER product button")
	public void user_click_three_in_one_contouring_roller_product_button() throws Exception {

		shop = new Shop(driver);

		shop.threeInOneContouringRollerProductButton();

	}

	@Given("User click THREE IN ONE CONTOURING ROLLER product add to cart button")
	public void user_click_three_in_one_contouring_roller_product_add_to_cart_button() throws Exception {

		shop.threeInOneContouringRollerProductAddToCartButton();

	}

	@Then("User click THREE IN ONE CONTOURING ROLLER product Proceed to checkout button")
	public void user_click_three_in_one_contouring_roller_product_proceed_to_checkout_button() throws Exception {

		shop.threeInOneContouringRollerProductProceedToCheckoutButton();

	}

	@Then("User enter THREE IN ONE CONTOURING ROLLER product Billing details")
	public void user_enter_three_in_one_contouring_roller_product_billing_details() throws Exception {

		shop.threeInOneContouringRollerProductBillingDetails();

	}

	@Then("User click THREE IN ONE CONTOURING ROLLER product place order button")
	public void user_click_three_in_one_contouring_roller_product_place_order_button() throws Exception {

		shop.threeInOneContouringRollerProductPlaceOrderButton();

	}

	@Then("User get THREE IN ONE CONTOURING ROLLER product order number and order details")
	public void user_get_three_in_one_contouring_roller_product_order_number_and_order_details() throws Exception {

		shop.threeInOneContouringRollerProductOrderNumberAndOrderDetails();

	}

	@Given("User click Wireless LED Mask product button")
	public void user_click_wireless_led_mask_product_button() throws Exception {

		shop = new Shop(driver);

		shop.wirelessLedMaskProductButton();

	}

	@Given("User click Wireless LED Mask product add to cart button")
	public void user_click_wireless_led_mask_product_add_to_cart_button() throws Exception {

		shop.wirelessLedMaskProductAddToCartButton();

	}

	@Then("User click Wireless LED Mask product Proceed to checkout button")
	public void user_click_wireless_led_mask_product_proceed_to_checkout_button() throws Exception {

		shop.wirelessLedMaskProductProceedToCheckoutButton();

	}

	@Then("User enter Wireless LED Mask product Billing details")
	public void user_enter_wireless_led_mask_product_billing_details() throws Exception {

		shop.wirelessLedMaskProductBillingDetails();

	}

	@Then("User click Wireless LED Mask product place order button")
	public void user_click_wireless_led_mask_product_place_order_button() throws Exception {

		shop.wirelessLedMaskProductPlaceOrderButton();

	}

	@Then("User get Wireless LED Mask product order number and order details")
	public void user_get_wireless_led_mask_product_order_number_and_order_details() throws Exception {

		shop.wirelessLedMaskProductOrderNumberAndOrderDetails();

	}

	@Given("User click Silk Face Mask product button")
	public void user_click_silk_face_mask_product_button() throws Exception {

		shop = new Shop(driver);

		shop.silkFaceMaskProductButton();

	}

	@Given("User click Silk Face Mask product add to cart button")
	public void user_click_silk_face_mask_product_add_to_cart_button() throws Exception {

		shop.silkFaceMaskProductAddToCartButton();

	}

	@Then("User click Silk Face Mask product Proceed to checkout button")
	public void user_click_silk_face_mask_product_proceed_to_checkout_button() throws Exception {

		shop.silkFaceMaskProductProceedToCheckoutButton();

	}

	@Then("User enter Silk Face Mask product Billing details")
	public void user_enter_silk_face_mask_product_billing_details() throws Exception {

		shop.silkFaceMaskProductBillingDetails();

	}

	@Then("User click Silk Face Mask product place order button")
	public void user_click_silk_face_mask_product_place_order_button() throws Exception {

		shop.silkFaceMaskProductPlaceOrderButton();

	}

	@Then("User get Silk Face Mask product order number and order details")
	public void user_get_silk_face_mask_product_order_number_and_order_details() throws Exception {

		shop.silkFaceMaskProductOrderNumberAndOrderDetails();

	}

	@Given("User click Vitamin Fortified Moisturizer product button")
	public void user_click_vitamin_fortified_moisturizer_product_button() throws Exception {

		shop = new Shop(driver);

		shop.vitaminFortifiedMoisturizerProductButton();

	}

	@Given("User click Vitamin Fortified Moisturizer product add to cart button")
	public void user_click_vitamin_fortified_moisturizer_product_add_to_cart_button() throws Exception {

		shop.vitaminFortifiedMoisturizerProductAddToCartButton();

	}

	@Then("User click Vitamin Fortified Moisturizer product Proceed to checkout button")
	public void user_click_vitamin_fortified_moisturizer_product_proceed_to_checkout_button() throws Exception {

		shop.vitaminFortifiedMoisturizerProductProceedToCheckoutButton();

	}

	@Then("User enter Vitamin Fortified Moisturizer product Billing details")
	public void user_enter_vitamin_fortified_moisturizer_product_billing_details() throws Exception {

		shop.vitaminFortifiedMoisturizerProductBillingDetails();

	}

	@Then("User click Vitamin Fortified Moisturizer product place order button")
	public void user_click_vitamin_fortified_moisturizer_product_place_order_button() throws Exception {

		shop.vitaminFortifiedMoisturizerProductPlaceOrderButton();

	}

	@Then("User get Vitamin Fortified Moisturizer product order number and order details")
	public void user_get_vitamin_fortified_moisturizer_product_order_number_and_order_details() throws Exception {

		shop.vitaminFortifiedMoisturizerProductOrderNumberAndOrderDetails();

	}
	
//	Book now, appointment, Contact us

	@Given("User click request an appointment")
	public void user_click_request_an_appointment() throws Exception {

		b = new BrowserLaunch(driver);

		b.browser();

		b.url();

		book = new BookNow(driver);

		book.requestAnAppointment();

	}

	@Then("User enter details for an appointment")
	public void user_enter_details_for_an_appointment() throws Exception {

		book.detailsForAnAppointment();

	}

	@Then("User click submit button")
	public void user_click_submit_button() throws Exception {
		book.submitButton();

	}
	
//	Blog 

	@Given("User enter blog page")
	public void user_enter_blog_page() throws Exception {

		b = new BrowserLaunch(driver);

		b.browser();

		b.url();

		blog = new Blog(driver);

		blog.enterBlogPage();

	}

	@Given("User click Explore a Non-Surgical Option post")
	public void user_click_explore_a_non_surgical_option_post() throws Exception {

		blog.exploreNonSurgicalOptionPost();

	}

	@When("User like the Explore a Non-Surgical Option post")
	public void user_like_the_explore_a_non_surgical_option_post() throws Exception {

		blog.likeExploreNonSurgicalOptionPost();

	}

	@When("User should enter name")
	public void user_should_enter_name() throws Exception {

		blog.userEnterName();

	}

	@When("User should enter email id")
	public void user_should_enter_email_id() throws Exception {

		blog.userEnterEmail();

	}

	@Then("User should enter a comment")
	public void user_should_enter_a_comment() throws Exception {

		blog.userEnterComment();

	}

	@Then("User post a comment in Explore a Non-Surgical Option")
	public void user_post_a_comment_in_explore_a_non_surgical_option() throws Exception {

		blog.postCommentNonSurgicalOption();

	}

	@Then("User get Your comment has been sent successfully message")
	public void user_get_your_comment_has_been_sent_successfully_message() throws Exception {

		blog.getSuccessMessage();

	}
	
//	Failed test case screenshot

	@AfterStep
	public static void failedScreenShot(Scenario scenario) throws Exception {

		try {

			if (scenario.isFailed()) {

				byte[] screenshotAs = ((TakesScreenshot) DriverManager.getDriver("chrome"))
						.getScreenshotAs(OutputType.BYTES);

				scenario.attach(screenshotAs, "image/png", "Failed screenshot");
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Unable to take screenshot");

		}

	}

}
