package br.com.annajulia.devfest.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import br.com.annajulia.devfest.model.Talk
import br.com.annajulia.devfest.navigation.navtype.TalkNavType
import br.com.annajulia.devfest.ui.screens.about.AboutScreen
import br.com.annajulia.devfest.ui.screens.home.HomeScreen
import br.com.annajulia.devfest.ui.screens.login.LoginScreen
import br.com.annajulia.devfest.ui.screens.signin.SignInScreen
import br.com.annajulia.devfest.ui.screens.splash.SplashScreen
import br.com.annajulia.devfest.ui.screens.talk.TalkDetailScreen
import kotlin.reflect.typeOf

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SplashRoute
    ){
        composable<SplashRoute> {
            SplashScreen (
                onNavigateToLogin = {
                    navController.navigate(LoginRoute){
                        popUpTo(SplashRoute){
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<LoginRoute> {
            LoginScreen(
                onLoginClick = {
                    navController.navigate(HomeRoute(email = it)){
                        popUpTo(LoginRoute){
                            inclusive = true
                        }
                    }
                },
                onSignInClick = {
                    navController.navigate(SignInRoute(email = it))
                }
            )
        }

        composable<AboutRoute> {
            AboutScreen {
                navController.popBackStack()
            }
        }

        composable<SignInRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<SignInRoute>()
            SignInScreen(
                email = args.email,
                onCreateAccountClick = {
                    navController.navigate(HomeRoute(email = it)){
                        popUpTo(LoginRoute){
                            inclusive = true
                        }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<HomeRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<HomeRoute>()
            HomeScreen(
                email = args.email,
                onAboutClick = {
                    navController.navigate(AboutRoute)
                },
                onLogoutClick = {
                    navController.navigate(LoginRoute){
                        popUpTo<HomeRoute>{
                            inclusive = true
                        }
                    }
                },
                onTalkClick = {
                    navController.navigate(TalkDetailRoute(talk = it))
                }
            )
        }

        composable<TalkDetailRoute>(
            typeMap = mapOf(
                typeOf<Talk>() to TalkNavType
            )
        ) { backStackEntry ->
            val args = backStackEntry.toRoute<TalkDetailRoute>()

            TalkDetailScreen(
                talk = args.talk,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}