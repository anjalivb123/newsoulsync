package com.meshminds.View;

import java.util.List;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class HomePage {

        // Navbar nav = new Navbar();

        Scene HomeScene, EventScene, fundraisescene, OldAgeHomeList_Scene, orphanCard_Scene;
        Stage HomeStage;
        Runnable handleback;

        public void setHomeScene(Scene homeScene) {
                this.HomeScene = homeScene;
        }

        public void setHomeStage(Stage homeStage) {
                this.HomeStage = homeStage;
        }

        public ScrollPane createScene() {
                Navbar nav = new Navbar();
                nav.setNavBar_Stage(HomeStage); // ✅ Crucial to avoid NullPointerException
                HBox NAV = nav.createNavbar();

                // HBox NAV = nav.createNavbar();

                Image image = new Image("assets\\Images\\Homepage\\old age.png");
                ImageView imageView = new ImageView(image);
                // imageView.fitWidthProperty().bind(mystage.widthProperty());

                imageView.setFitWidth(1520);
                imageView.setFitHeight(600);
                imageView.setOpacity(0.8);
                imageView.setPreserveRatio(false);
                Text animatedText = new Text("\n Bring smiles to their wrinkles \n With love and respect.");
                animatedText.setFill(Color.WHITE);
                animatedText.setFont(Font.font("Inter", FontWeight.BOLD, 40));

                VBox textContainer = new VBox(animatedText);
                // textContainer.setPadding(new Insets(20, 0, 0, 20)); // Add padding from
                // top-left
                StackPane.setAlignment(textContainer, Pos.TOP_LEFT); // Align VBox in StackPane

                // StackPane with image and text
                StackPane imgbox = new StackPane(imageView, textContainer);

                // 2nd Poster
                Image image1 = new Image("assets\\Images\\Homepage\\Poster2.jpg");
                ImageView imageView1 = new ImageView(image1);
                // imageView.fitWidthProperty().bind(mystage.widthProperty());

                imageView1.setFitWidth(1520);
                imageView1.setFitHeight(600);
                imageView1.setOpacity(0.8);
                imageView1.setPreserveRatio(false);
                Text animatedText1 = new Text(
                                "Education lights the path to hope,\nAnd we make sure no one walks in darkness.");
                animatedText1.setFill(Color.WHITE);
                animatedText1.setFont(Font.font("Inter", FontWeight.BOLD, 40));

                VBox textContainer1 = new VBox(animatedText1);
                textContainer1.setPadding(new Insets(30, 0, 0, 30)); // Add padding from top-left
                StackPane.setAlignment(textContainer1, Pos.TOP_LEFT); // Align VBox in StackPane

                // StackPane with image and text
                StackPane imgbox1 = new StackPane(imageView1, textContainer1);

                // 3Poster

                Image image2 = new Image("assets\\Images\\Homepage\\Image.jpeg");
                ImageView imageView2 = new ImageView(image2);
                // imageView.fitWidthProperty().bind(mystage.widthProperty());

                imageView2.setFitWidth(1520);
                imageView2.setFitHeight(600);
                imageView2.setOpacity(0.8);
                imageView2.setPreserveRatio(false);
                Text animatedText2 = new Text(" We build safe spaces with love and trust,\n" +
                                "Where a healthy environment comes first.");
                animatedText2.setFill(Color.WHITE);
                animatedText2.setFont(Font.font("Inter", FontWeight.BOLD, 40));

                VBox textContainer2 = new VBox(animatedText2);
                // textContainer2.setPadding(new Insets(30, 30, 0, 0)); // Add padding from
                // top-left
                StackPane.setAlignment(textContainer2, Pos.TOP_RIGHT); // Align VBox in StackPane

                // StackPane with image and text
                StackPane imgbox2 = new StackPane(imageView2, textContainer2);
                // 3rd Poster

                Image image3 = new Image("assets\\Images\\Homepage\\poster4.jpg");
                ImageView imageView3 = new ImageView(image3);
                // imageView.fitWidthProperty().bind(mystage.widthProperty());

                imageView3.setFitWidth(1520);
                imageView3.setFitHeight(600);
                imageView3.setOpacity(0.8);
                imageView3.setPreserveRatio(false);
                Text animatedText3 = new Text(" Bring smiles to their wrinkles \n With love and respect.");
                animatedText3.setFill(Color.WHITE);
                animatedText3.setFont(Font.font("Inter", FontWeight.BOLD, 40));

                VBox textContainer3 = new VBox(animatedText3);
                // Add padding from top-left
                StackPane.setAlignment(textContainer3, Pos.TOP_LEFT); // Align VBox in StackPane

                // StackPane with image and text
                StackPane imgbox4 = new StackPane(imageView3, textContainer3);

                StackPane bannerSlider = new StackPane();
                bannerSlider.setPrefHeight(600);

                // List of all your StackPanes
                List<StackPane> posters = List.of(imgbox, imgbox1, imgbox2, imgbox4);

                // Set only the first visible initially
                for (int i = 0; i < posters.size(); i++) {
                        posters.get(i).setVisible(i == 0);
                        bannerSlider.getChildren().add(posters.get(i));
                }

                // Animation Logic
                Timeline sliderTimeline = new Timeline();
                int[] currentIndex = { 0 };

                sliderTimeline.getKeyFrames().addAll(
                                new KeyFrame(Duration.seconds(2), e -> {
                                        
                                        StackPane current = posters.get(currentIndex[0]);
                                        current.setVisible(false);

                                        currentIndex[0] = (currentIndex[0] + 1) % posters.size();
                                        StackPane next = posters.get(currentIndex[0]);
                                        next.setVisible(true);

                                        // Fade in animation
                                        FadeTransition fadeIn = new FadeTransition(Duration.seconds(1), next);
                                        fadeIn.setFromValue(0.0);
                                        fadeIn.setToValue(1.0);
                                        fadeIn.play();
                                }));
                sliderTimeline.setCycleCount(Animation.INDEFINITE);
                sliderTimeline.play();

                // Events

                Text event = new Text(" Events");
               event.setFont(Font.font("Georgia", FontWeight.BOLD, 30));

                HBox cardContainer = new HBox(20);
                cardContainer.setPadding(new Insets(30));

                VBox card1 = createCard("assets\\Images\\Homepage\\exibition.jpg", "Charity for Education",
                                "Education charities make learning possible for students of all ages, from pre-school to graduate school.");

                VBox card2 = createCard("assets\\Images\\Homepage\\tree.jpeg", "Help Little Hands",
                                "Support from parents is key to helping kids do well academically.");

                VBox card3 = createCard("assets\\Images\\Homepage\\images (1).jpeg", "Save Children",
                                "Every child deserves the best chance for a bright future. And that’s why we are profoundly committed towards ensuring that children not only survive, but thrive.");
                VBox card4 = createCard("assets\\Images\\Homepage\\health-checkup.jpg", "Charity for Education",
                                "Education charities make learning possible for students of all ages, from pre-school to graduate school.");

                VBox card5 = createCard("assets\\Images\\Homepage\\images (2).jpeg", "Help Little Hands",
                                "Support from parents is key to helping kids do well academically.");

                VBox card6 = createCard("assets\\Images\\Homepage\\images (2).jpeg", "Save Children",
                                "Every child deserves the best chance for a bright future. And that’s why we are profoundly committed towards ensuring that children not only survive, but thrive.");
                cardContainer.getChildren().addAll(card1, card2, card3, card4, card5, card6);

                // What we provide

                Text Service = new Text(" Why To Choose Us?");
                Service.setFont(Font.font("Georgia", FontWeight.BOLD, 30));
                // Service.setTextAlignment(TextAlignment.CENTER);
                GridPane grid = new GridPane();
                grid.setPadding(new Insets(80));
                grid.setHgap(200);
                grid.setVgap(100);
                grid.setPadding(new Insets(0, 18, 0, 180));

                // Images
                String[] imagePaths = {
                                "assets\\Images\\Homepage\\care1.png",
                                "assets\\Images\\Homepage\\healthfacility.png",
                                "assets\\Images\\Homepage\\quality.png",
                                "assets\\Images\\Homepage\\consultation.png",
                                "assets\\Images\\Homepage\\homeenvironment.png",
                                "assets\\Images\\Homepage\\education.png",
                                "assets\\Images\\Homepage\\activity.png",
                                "assets\\Images\\Homepage\\quality.png"
                };
                String[] titles = {
                                "24/7 Care",
                                "Health Facility",
                                "Quality Food",
                                "Health Consultation",
                                "Home safely",
                                "Education Development",
                                "Engaging Activities",
                                "Quality Support"
                };
                int columns = 4;
                int row = 0, col = 0;

                for (int i = 0; i < imagePaths.length; i++) {
                        Image grimg = new Image(imagePaths[i]);
                        ImageView grimgv = new ImageView(grimg);
                        grimgv.setFitWidth(150);
                        grimgv.setFitHeight(100);
                        grimgv.setPreserveRatio(true);

                        Label label = new Label(titles[i]);
                        label.setFont(Font.font("Inter", FontWeight.BOLD, 15));
                        // label.setStyle("-fx-text-fill:rgb(59, 10, 50);");

                        // label.setStyle("-fx-font-weight: bold; -fx-padding: 5px;");

                        VBox vbox = new VBox(grimgv, label);
                        vbox.setAlignment(Pos.CENTER);
                        vbox.setSpacing(5);

                        grid.add(vbox, col, row);

                        col++;
                        if (col >= columns) {
                                col = 0;
                                row++;
                        }
                }

                // What we do
                Image addimage = new Image("assets\\Images\\Homepage\\addimg.jpg");
                ImageView addimageView = new ImageView(addimage);
                addimageView.setFitWidth(350);
                addimageView.setFitHeight(350);
                Circle clip = new Circle(175, 175, 175); // centerX, centerY, radius
                addimageView.setClip(clip);
                // addimageView.setPreserveRatio(true);

                // Title text
                Label addtitle = new Label("Discover the joy of\nQuality time");
                addtitle.setFont(Font.font("Georgia", FontWeight.BOLD, 30));
                addtitle.setStyle("-fx-text-fill:rgb(59, 10, 50);");

                // Description text
                Label adddesc = new Label(
                                " At our old age home, we believe in making every day meaningful\n Team spends quality time with the elderly through conversations,\n music, games, storytelling, and gentle walks.\n We’re not just caregivers—we’re companions, ensuring\n they feel heard, valued, and never alone.");
                adddesc.setFont(Font.font("Inter", 20));

                // VBox for text
                VBox textBox = new VBox(20, addtitle, adddesc);
                textBox.setAlignment(Pos.CENTER_LEFT);
                // textBox.setPadding(new Insets(20));

                // HBox layout
                HBox addBox = new HBox(250, addimageView, textBox);
                addBox.setPadding(new Insets(50, 100, 50, 150));
                addBox.setAlignment(Pos.CENTER_LEFT);

                // Orphanadd
                Image orphanimage = new Image("assets\\Images\\Homepage\\Soul.png");
                ImageView orphan = new ImageView(orphanimage);
                orphan.setFitWidth(350);
                orphan.setFitHeight(350);
                Circle clip1 = new Circle(175, 175, 175); // centerX, centerY, radius
                orphan.setClip(clip1);
                // addimageView.setPreserveRatio(true);

                // Title text
                Label orphantitle = new Label(
                                "Little Hands, Big Smiles: Our Children, Our Future,\n Our Friendly Environment");
                orphantitle.setFont(Font.font("Georgia", FontWeight.BOLD, 30));
                orphantitle.setStyle("-fx-text-fill:rgb(59, 10, 50);");

                // Description text
                Label orLabel = new Label(
                                "We believe every child deserves a world where they can\n explore, learn, and grow in a nurturing and friendly environment.\n Our commitment is to foster spaces that spark\n curiosity, encourage imagination, and promote a sense of belonging.\n We champion a world where safety, kindness, and respect\n are paramount, allowing our children to flourish into \nconfident, compassionate individuals. ");
                orLabel.setFont(Font.font("Inter", 20));

                // VBox for text
                VBox textBox2 = new VBox(20, orphantitle, orLabel);
                textBox2.setAlignment(Pos.CENTER_LEFT);
                // textBox.setPadding(new Insets(20));

                // HBox layout
                HBox addBox2 = new HBox(250, textBox2, orphan);
                addBox2.setPadding(new Insets(50, 100, 50, 150));
                addBox2.setAlignment(Pos.CENTER_LEFT);

                // 3addbox
                Image add2image = new Image("assets\\Images\\Homepage\\independent.jpg");
                ImageView add2imageView = new ImageView(add2image);
                add2imageView.setFitWidth(350);
                add2imageView.setFitHeight(350);
                Circle clip2 = new Circle(175, 175, 175); // centerX, centerY, radius
                add2imageView.setClip(clip2);
                // addimageView.setPreserveRatio(true);

                // Title text
                Label add2title = new Label("Discover the joy of\nQuality time");
                add2title.setFont(Font.font("Georgia", FontWeight.BOLD, 30));
                add2title.setStyle("-fx-text-fill:rgb(59, 10, 50);");

                // Description text
                Label add2esc = new Label(
                                " At our old age home, we believe in making every day meaningful\n Team spends quality time with the elderly through conversations,\n music, games, storytelling, and gentle walks.\n We’re not just caregivers—we’re companions, ensuring\n they feel heard, valued, and never alone.");
                add2esc.setFont(Font.font("Inter", 20));

                // VBox for text
                VBox text2Box = new VBox(20, add2title, add2esc);
                text2Box.setAlignment(Pos.CENTER_LEFT);
                // textBox.setPadding(new Insets(20));

                // HBox layout
                HBox add3Box = new HBox(250, add2imageView, text2Box);
                add3Box.setPadding(new Insets(50, 100, 50, 150));
                add3Box.setAlignment(Pos.CENTER_LEFT);

                // 4add
                Image add4image = new Image("assets\\Images\\Homepage\\orpanquality.jpg");
                ImageView add4 = new ImageView(add4image);
                add4.setFitWidth(350);
                add4.setFitHeight(350);
                Circle clip3 = new Circle(175, 175, 175); // centerX, centerY, radius
                add4.setClip(clip3);
                // addimageView.setPreserveRatio(true);

                // Title text
                Label title4 = new Label("Discover the joy of\nQuality time");
                title4.setFont(Font.font("Georgia", FontWeight.BOLD, 30));
                title4.setStyle("-fx-text-fill:rgb(59, 10, 50);");

                // Description text
                Label Label4 = new Label(
                                " At our old age home, we believe in making every day meaningful\n Team spends quality time with the elderly through conversations,\n music, games, storytelling, and gentle walks.\n We’re not just caregivers—we’re companions, ensuring\n they feel heard, valued, and never alone.");
                Label4.setFont(Font.font("Inter", 20));

                // VBox for text
                VBox textBox4 = new VBox(20, title4, Label4);
                textBox4.setAlignment(Pos.CENTER_LEFT);
                // textBox.setPadding(new Insets(20));

                // HBox layout
                HBox addBox3 = new HBox(250, textBox4, add4);
                addBox3.setPadding(new Insets(50, 100, 50, 150));
                addBox3.setAlignment(Pos.CENTER_LEFT);

                ScrollPane horizontalScroll = new ScrollPane(cardContainer);
                horizontalScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // Allow horizontal scrolling only
                                                                                  // if needed
                horizontalScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                // horizontalScroll.setFitToHeight(true);
                // horizontalScroll.setStyle("-fx-background: transparent; -fx-background-color:
                // transparent;");

                // Footer
                HBox Footer = createFooter();

                VBox mainvbox = new VBox(20, NAV, bannerSlider, event, horizontalScroll, Service, grid, addBox, addBox2,
                                add3Box, addBox3, Footer);

                ScrollPane sp = new ScrollPane(mainvbox);
                sp.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                sp.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                sp.setFitToWidth(true);
                return sp;

        }

        private VBox createCard(String imagePath, String titleText, String descriptionText) {
                VBox card = new VBox(10);
                card.setAlignment(Pos.TOP_LEFT);
                card.setPadding(new Insets(20));
                card.setPrefWidth(400);

                card.setStyle("-fx-background-color: white;");

                ImageView imageView = new ImageView(new Image(imagePath));
                imageView.setFitWidth(400);
                imageView.setFitHeight(200);

                // Title
                Label Heading = new Label(titleText);
                Heading.setFont(Font.font("Inter", FontWeight.BOLD, 16));
                Heading.setTextFill(Color.BLACK);

                // Description
                Label description = new Label(descriptionText);
                description.setWrapText(true);
                description.setFont(Font.font("Inter", 13));
                description.setTextFill(Color.DIMGRAY);
                description.setAlignment(Pos.TOP_LEFT);

                card.getChildren().addAll(imageView, Heading, description);
                return card;
        }

        public static HBox createFooter() {
                // Main footer container
                HBox footer = new HBox(250);
                footer.setAlignment(Pos.TOP_CENTER);
                footer.setPadding(new Insets(20));
                footer.setStyle("-fx-background-color:black");

                // 1. Description Section
                VBox description = new VBox(10);
                Text name = new Text("SoulSync");
                name.setFont(Font.font("Inter", FontWeight.BOLD, 17));
                name.setFill(Color.WHITE);
                Image img1 = new Image("assets\\Images\\Homepage\\instagram.png");
                ImageView imgv1 = new ImageView(img1);
                imgv1.setFitHeight(30);
                imgv1.setFitWidth(30);

                Image img2 = new Image("assets\\Images\\Homepage\\linkedin.png");

                ImageView imgv2 = new ImageView(img2);
                imgv2.setFitHeight(30);
                imgv2.setFitWidth(30);
                Image img3 = new Image("assets\\Images\\Homepage\\facebook.png");
                ImageView imgv3 = new ImageView(img3);
                imgv3.setFitHeight(30);
                imgv3.setFitWidth(30);
                HBox iBox = new HBox(10, imgv1, imgv2, imgv3);
                description.getChildren().addAll(
                                name, iBox);

                // 2. Services Section
                VBox services = new VBox(10);
                Text title2 = new Text("Services");
                title2.setFont(Font.font("Inter", FontWeight.BOLD, 17));
                title2.setFill(Color.WHITE);
                services.getChildren().addAll(
                                title2,
                                createLabel("- Orphanage"),
                                createLabel("- Old Age Homes"),
                                createLabel("- Events"),
                                createLabel("- Funds Raise"));

                // 3. Facilities Section
                VBox facilities = new VBox(10);
                Text title3 = new Text("Explore Facilities");
                title3.setFont(Font.font("Arial", FontWeight.BOLD, 17));
                title3.setFill(Color.WHITE);
                facilities.getChildren().addAll(
                                title3,
                                createLabel("- 24/7 Care"),
                                createLabel("- Healthy Meals"),
                                createLabel("- Health Facility"),
                                createLabel("- Engaging Activities"),
                                createLabel("- Education For Orphans"));

                // 4. Contact Section
                VBox contact = new VBox(20);
                Text title4 = new Text("Get in Touch");
                title4.setFont(Font.font("Inter", FontWeight.BOLD, 17));
                title4.setFill(Color.WHITE);

                contact.getChildren().addAll(
                                title4,
                                createLabel("Phone: +91 2134213456"),
                                createLabel("Email: SoulSync@gmail.com"),
                                createLabel("Address: Malhar Srushti \nopp rd of Sinhgad Law College\nPune 411046")

                );

                footer.getChildren().addAll(description, services, facilities, contact);
                return footer;
        }

        private static Label createLabel(String text) {
                Label label = new Label(text);
                label.setTextFill(Color.WHITE);
                // label.setWrapText(true);
                return label;
        }

        // HBox createNavbar() {
        // Text nav1 = new Text("HOME");
        // nav1.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        // nav1.setFill(Color.WHITE);

        // Text nav2 = new Text("ORPHANAGE");
        // nav2.setFill(Color.WHITE);

        // nav2.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        // nav2.setOnMouseClicked(e -> {
        // initOrphanCard();
        // HomeStage.setScene(orphanCard_Scene);

        // });

        // Text nav3 = new Text("OLD AGE");
        // nav3.setFill(Color.WHITE);
        // nav3.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        // nav3.setOnMouseClicked(event -> {
        // initOldAgeList();
        // HomeStage.setScene(OldAgeHomeList_Scene);
        // });

        // Text nav4 = new Text("EVENTS");
        // nav4.setOnMouseClicked(event -> {
        // initialize();
        // HomeStage.setScene(EventScene);
        // });

        // nav4.setFill(Color.WHITE);
        // nav4.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        // Text nav5 = new Text("FUNDS RAISE");
        // nav5.setFill(Color.WHITE);
        // nav5.setOnMouseClicked(event -> {
        // initialize1();
        // HomeStage.setScene(fundraisescene);
        // });
        // nav5.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        // Text nav6 = new Text("ABOUT US");
        // nav6.setFill(Color.WHITE);
        // nav6.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        // Text nav7 = new Text("SETTINGS");
        // nav7.setFill(Color.WHITE);
        // nav7.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        // HBox NAVR = new HBox(30, nav1, nav2, nav3, nav4, nav5, nav6, nav7);
        // NAVR.setAlignment(Pos.CENTER_RIGHT);

        // // NAVR.setAlignment(Pos.CENTER);

        // // logo hbox
        // VBox ib = new VBox(5);
        // Image logo = new Image("assets\Images\Homepage\logo.png");
        // ImageView imgv = new ImageView(logo);
        // imgv.setFitWidth(100);
        // imgv.setFitHeight(100);
        // ib.getChildren().addAll(imgv);
        // ib.setVisible(true);
        // HBox logo1 = new HBox(600, ib, NAVR);// MAIN NAV BAR hBOX
        // logo1.setStyle("-fx-background-color: rgba(207, 89, 169, 1)");
        // return logo1;
        // }

        private void initialize() {
                Events event = new Events();
                event.setEventstage(HomeStage);
                EventScene = new Scene(event.createScene(handleback), 500, 500);
                event.setEventScene(EventScene);
        }

        private void initialize1() {
                FundRaise fund = new FundRaise();
                fund.setFundraisestage(HomeStage);
                fundraisescene = new Scene(fund.createscene(handleback), 500, 500);
                fund.setFundraisescene(fundraisescene);
        }

        private void initOldAgeList() {
                OldAgeHomeList oldAgeList = new OldAgeHomeList();
                oldAgeList.setOldAgeHomeList_Stage(HomeStage);
                OldAgeHomeList_Scene = new Scene(oldAgeList.getOldAgeHomeListPane(), 1000, 800);
                oldAgeList.setOldAgeHomeList_Scene(OldAgeHomeList_Scene);
        }

        private void initOrphanCard() {
                OrphanCards orphanCard = new OrphanCards();
                orphanCard.setOrphanCard_Stage(HomeStage);
                orphanCard_Scene = new Scene(orphanCard.getOrphanCardsPane(), 1000, 800);
                orphanCard.setOrphanCard_Scene(orphanCard_Scene);
        }

        private void handlebtn() {
                HomeStage.setScene(HomeScene);
        }

        

}
